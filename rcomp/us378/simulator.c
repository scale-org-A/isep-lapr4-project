// simulator.c
#include <limits.h>
#include <signal.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <getopt.h>
#include <stdbool.h>
#include <time.h>

#include "common.h"   // for Command, Report
#include "drone.h"    // for processCommand()
#include "simulation.h" // for runSimulation()
#include "signals.h"
#include "communication.h"
#include "threads.h"

#define SERVER_PORT 5000


// --- Variables for server mode only ---
// We'll use these only in server mode to avoid conflicts with the global ones
static Simulation *server_sim = NULL;
static volatile sig_atomic_t server_termination_requested = 0;


/* Visualization functionality removed as per US378 requirement */
#if 0

    (void)arg; // Unused
    
    fprintf(stderr, "\n🚁 ═══════════════════════════════════════════════════════════════\n");
    fprintf(stderr, "🎮 DRONE SIMULATION SERVER - VISUALIZATION STARTED 🎮\n");
    fprintf(stderr, "🚁 ═══════════════════════════════════════════════════════════════\n\n");
    
    // Main visualization loop
    while (!server_termination_requested) {
        // Clear screen (ANSI escape sequence)
        fprintf(stderr, "\033[2J\033[H");
        
        // Display simulation header
        time_t current_time = time(NULL);
        struct tm *time_info = localtime(&current_time);
        char time_str[64];
        strftime(time_str, sizeof(time_str), "%Y-%m-%d %H:%M:%S", time_info);
        
        fprintf(stderr, "╔════════════════════════════════════════════════════════════╗\n");
        fprintf(stderr, "║             DRONE SIMULATION SERVER - LIVE VIEW            ║\n");
        fprintf(stderr, "╠════════════════════════════════════════════════════════════╣\n");
        fprintf(stderr, "║ Time: %-50s ║\n", time_str);
        
        if (server_sim) {
            fprintf(stderr, "║ Active Drones: %-43d ║\n", server_sim->numDrones);
            fprintf(stderr, "║ Simulation Space: %dx%dx%-37d ║\n", 
                    server_sim->maxX, server_sim->maxY, server_sim->maxZ);
        } else {
            fprintf(stderr, "║ Simulation not initialized                               ║\n");
        }
        fprintf(stderr, "╠════════════════════════════════════════════════════════════╣\n");
        fprintf(stderr, "║                      ACTIVE DRONES                         ║\n");
        fprintf(stderr, "╠════════════════════════════════════════════════════════════╣\n");
        
        // Display drone information
        if (server_sim && server_sim->drones) {
            for (unsigned int i = 0; i < server_sim->numDrones; i++) {
                fprintf(stderr, "║ Drone %2u: Position (%4d, %4d, %4d) Angle: %3d°          ║\n", 
                        i, 
                        server_sim->drones[i].position.x,
                        server_sim->drones[i].position.y,
                        server_sim->drones[i].position.z,
                        server_sim->drones[i].lastReport.Report.angle);
            }
            
            // If no drones, show a message
            if (server_sim->numDrones == 0) {
                fprintf(stderr, "║ No active drones connected                              ║\n");
            }
        } else {
            fprintf(stderr, "║ Simulation not initialized                               ║\n");
        }
        
        fprintf(stderr, "╚════════════════════════════════════════════════════════════╝\n");
        
        // Additional information
        fprintf(stderr, "\nServer is listening on port %d\n", SERVER_PORT);
        fprintf(stderr, "Press Ctrl+C to terminate the server\n\n");
        
        // Sleep for a short time before refreshing
        sleep(1);
#endif /* end of removed visualization */
    


// Server-specific signal handler
static void server_signal_handler(int sig) { 
    server_termination_requested = 1;
    fprintf(stderr, "Signal %d received, server terminating...\n", sig);
}

// Handle one client connection:
static void *handle_client(void *arg) {
    int fd = *(int*)arg;
    free(arg);
    
    // Assign a drone ID for this client
    static unsigned int next_drone_id = 0;
    unsigned int drone_id;
    
    pthread_mutex_t mutex = PTHREAD_MUTEX_INITIALIZER;
    
    pthread_mutex_lock(&mutex);
    drone_id = next_drone_id++;
    
    // Make sure we don't exceed MAX_DRONES
    if (drone_id >= MAX_DRONES) {
        fprintf(stderr, "Maximum number of drones reached, rejecting client\n");
        pthread_mutex_unlock(&mutex);
        close(fd);
        return NULL;
    }
    
    // Initialize the drone in the simulation
    if (server_sim && server_sim->drones) {
        server_sim->drones[drone_id].id = drone_id;
        server_sim->drones[drone_id].position.x = 0;
        server_sim->drones[drone_id].position.y = 0;
        server_sim->drones[drone_id].position.z = 0;
        server_sim->drones[drone_id].pid = getpid(); // Use current process ID
        
        // Initialize the last report
        server_sim->drones[drone_id].lastReport.Report.droneID = drone_id;
        server_sim->drones[drone_id].lastReport.Report.currentPosition.x = 0;
        server_sim->drones[drone_id].lastReport.Report.currentPosition.y = 0;
        server_sim->drones[drone_id].lastReport.Report.currentPosition.z = 0;
        server_sim->drones[drone_id].lastReport.Report.angle = 0;
        
        // Update drone count
        server_sim->numDrones = next_drone_id;
        server_sim->dronesLeft = next_drone_id;
    }
    pthread_mutex_unlock(&mutex);
    
    fprintf(stderr, "Client connected as Drone %u\n", drone_id);
    
    // Initialize position for this client
    Coords pos = { 0, 0, 0 };
    int angle = 0;

    while (!server_termination_requested) {
        uint32_t netlen;
        if (recv(fd, &netlen, 4, 0) <= 0) {
            fprintf(stderr, "Drone %u disconnected or receive error\n", drone_id);
            break;
        }
        
        uint32_t len = ntohl(netlen);
        if (len != sizeof(Command)) {
            fprintf(stderr, "Invalid command size from Drone %u: expected %zu, got %u\n", 
                    drone_id, sizeof(Command), len);
            break;
        }

        Command cmd;
        if (recv(fd, &cmd, len, 0) <= 0) {
            fprintf(stderr, "Error receiving command data from Drone %u\n", drone_id);
            break;
        }
        
        // Debug: Print the received command
        fprintf(stderr, "Received command from Drone %u: type=%d\n", drone_id, cmd.instruction);
        
        // Validate instruction type
        if (cmd.instruction < 0 || cmd.instruction > 2) {
            fprintf(stderr, "Invalid instruction type from Drone %u: %d\n", drone_id, cmd.instruction);
            // Continue processing anyway, processCommand will handle it
        }

        // Process the command and update position
        processCommand(cmd, &pos);
        
        // If this is a ROTATE command, update the angle
        if (cmd.instruction == ROTATE) {
            angle = cmd.argument.angle;
        }

        // Create the report
        Report rpt = {
            .droneID = drone_id,
            .currentPosition = pos,
            .angle = angle
        };
        
        // Update the drone's position in the simulation for visualization
        if (server_sim && server_sim->drones) {
            pthread_mutex_lock(&mutex);
            server_sim->drones[drone_id].position = pos;
            server_sim->drones[drone_id].lastReport.Report = rpt;
            pthread_mutex_unlock(&mutex);
        }
        
        // Debug: Print the report being sent
        fprintf(stderr, "Sending report: Drone %u @ (%d,%d,%d) angle=%d\n", 
                rpt.droneID, rpt.currentPosition.x, rpt.currentPosition.y, rpt.currentPosition.z, rpt.angle);
                
        uint32_t rlen = htonl(sizeof(rpt));
        send(fd, &rlen, 4, 0);
        send(fd, &rpt, sizeof(rpt), 0);
    }
    
    // Mark this drone as inactive
    if (server_sim && server_sim->drones) {
        pthread_mutex_lock(&mutex);
        if (server_sim->dronesLeft > 0) {
            server_sim->dronesLeft--;
        }
        pthread_mutex_unlock(&mutex);
    }
    
    close(fd);
    fprintf(stderr, "Drone %u handler thread exiting\n", drone_id);
    return NULL;

    close(fd);
    return NULL;
}

// Function to start the simulator in server mode
void start_server_mode() {
    // Initialize simulation structure with proper values
    server_sim = malloc(sizeof(*server_sim));
    if (!server_sim) { perror("malloc"); exit(1); }
    
    // Set reasonable bounds for the simulation space
    server_sim->maxX = 1000;
    server_sim->maxY = 1000;
    server_sim->maxZ = 500;
    server_sim->timeout = 300; // 5 minutes timeout
    server_sim->timeStepMs = 100;
    server_sim->currentSteps = 1;
    server_sim->isRunning = true;
    server_sim->numDrones = 0;
    server_sim->dronesLeft = 0;
    
    // Allocate space for drones (will be populated as clients connect)
    server_sim->drones = malloc(MAX_DRONES * sizeof(DroneProcess));
    if (!server_sim->drones) { perror("malloc"); free(server_sim); exit(1); }
    
    // We need to set the global sim pointer for processCommand to work
    sim = server_sim;
    
    // Open report files for logging
    extern FILE *reportFile;
    extern FILE *collisionsFile;
    
    reportFile = fopen("Report.txt", "w");
    if (!reportFile) {
        perror("Error opening Report.txt");
        free(server_sim->drones);
        free(server_sim);
        exit(EXIT_FAILURE);
    }
    
    collisionsFile = fopen("collisions.txt", "w");
    if (!collisionsFile) {
        perror("Opening collisions.txt");
        fclose(reportFile);
        free(server_sim->drones);
        free(server_sim);
        exit(EXIT_FAILURE);
    }
    
    // Initialize and start simulation threads
    if (createThreads() != 0) {
        fprintf(stderr, "Failed to create simulation threads\n");
        if (reportFile) fclose(reportFile);
        if (collisionsFile) fclose(collisionsFile);
        free(server_sim->drones);
        free(server_sim);
        exit(EXIT_FAILURE);
    }
    

    
    // Set up signal handler
    struct sigaction sa;
    sa.sa_handler = server_signal_handler;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGINT, &sa, NULL);
    sigaction(SIGTERM, &sa, NULL);

    int listen_fd = socket(AF_INET, SOCK_STREAM, 0);
    if (listen_fd < 0) { perror("socket"); exit(1); }
    
    // Set socket option to reuse address
    int opt = 1;
    if (setsockopt(listen_fd, SOL_SOCKET, SO_REUSEADDR, &opt, sizeof(opt)) < 0) {
        perror("setsockopt");
        exit(1);
    }

    struct sockaddr_in srv = {
        .sin_family      = AF_INET,
        .sin_addr.s_addr = INADDR_ANY,
        .sin_port        = htons(SERVER_PORT)
    };
    if (bind(listen_fd, (struct sockaddr*)&srv, sizeof(srv)) < 0) {
        perror("bind"); exit(1);
    }
    if (listen(listen_fd, 10) < 0) {
        perror("listen"); exit(1);
    }
    fprintf(stderr, "Simulator listening on port %d\n", SERVER_PORT);

    while (!server_termination_requested) {
        int *client_fd = malloc(sizeof(int));
        if (!client_fd) {
            perror("malloc");
            continue;
        }
        
        // Set timeout for accept to check for termination
        struct timeval tv;
        tv.tv_sec = 1;
        tv.tv_usec = 0;
        fd_set readfds;
        FD_ZERO(&readfds);
        FD_SET(listen_fd, &readfds);
        
        int activity = select(listen_fd + 1, &readfds, NULL, NULL, &tv);
        if (activity < 0 && errno != EINTR) {
            perror("select");
            continue;
        }
        
        if (activity == 0 || server_termination_requested) {
            free(client_fd);
            continue;  // Timeout or termination requested
        }
        
        *client_fd = accept(listen_fd, NULL, NULL);
        if (*client_fd < 0) { 
            perror("accept"); 
            free(client_fd); 
            continue; 
        }

        fprintf(stderr, "Client connected\n");
        pthread_t tid;
        if (pthread_create(&tid, NULL, handle_client, client_fd) != 0) {
            perror("pthread_create");
            close(*client_fd);
            free(client_fd);
            continue;
        }
        pthread_detach(tid);
    }

    fprintf(stderr, "Server shutting down\n");
    close(listen_fd);
    
    // Clean up simulation resources
    terminateThreads(); // Stop simulation threads
    

    
    // Close report files
    extern FILE *reportFile;
    extern FILE *collisionsFile;
    
    if (reportFile) {
        fclose(reportFile);
        reportFile = NULL;
    }
    
    if (collisionsFile) {
        fclose(collisionsFile);
        collisionsFile = NULL;
    }
    
    // Generate final report
    generateFinalReport("finalReport.txt");
    
    // Free memory
    if (server_sim) {
        if (server_sim->drones) {
            free(server_sim->drones);
        }
        free(server_sim);
    }
    
    sim = NULL; // Reset the global pointer
}

void print_usage(const char *program_name) {
    fprintf(stderr, "Usage: %s [OPTIONS]\n", program_name);
    fprintf(stderr, "Options:\n");
    fprintf(stderr, "  -s, --server        Run in server mode for remote drone runners\n");
    fprintf(stderr, "  -h, --help          Display this help message\n");
}

int main(int argc, char **argv) {
    bool server_mode = false;
    
    // Define long options
    static struct option long_options[] = {
        {"server", no_argument, 0, 's'},
        {"help", no_argument, 0, 'h'},
        {0, 0, 0, 0}
    };
    
    int opt;
    int option_index = 0;
    
    // Parse command line options
    while ((opt = getopt_long(argc, argv, "sh", long_options, &option_index)) != -1) {
        switch (opt) {
            case 's':
                server_mode = true;
                break;

            case 'h':
                print_usage(argv[0]);
                return EXIT_SUCCESS;
            default:
                print_usage(argv[0]);
                return EXIT_FAILURE;
        }
    }
    
    if (server_mode) {
        fprintf(stderr, "Starting simulator in server mode\n");
        start_server_mode();
    }
    
    return EXIT_SUCCESS;
}
