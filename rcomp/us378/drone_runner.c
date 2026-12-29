// drone_runner.c
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <unistd.h>
#include <signal.h>
#include <getopt.h>
#include <stdbool.h>

#include "common.h"         // Command, Report
#include "communication.h"  // deserializeCommand()

#define SERVER_PORT 5000
#define DEFAULT_TIMEOUT_SEC 30

// Global flag for handling signals
volatile sig_atomic_t terminationRequested = 0;

// Signal handler function
void signalHandler(int sig) {
    terminationRequested = 1;
    fprintf(stderr, "Signal %d received, terminating...\n", sig);
    
    // We don't exit here to allow proper cleanup
    // The main loop will check terminationRequested flag
}

// Function to print usage information
void print_usage(const char *program_name) {
    fprintf(stderr, "Usage: %s [OPTIONS] <server-ip> <commands-file>\n", program_name);
    fprintf(stderr, "Options:\n");
    fprintf(stderr, "  -t, --timeout SECONDS  Set timeout in seconds (default: %d)\n", DEFAULT_TIMEOUT_SEC);
    fprintf(stderr, "  -v, --verbose         Enable verbose output\n");
    fprintf(stderr, "  -h, --help            Display this help message\n");
}

int main(int argc, char **argv) {
    int timeout_sec = DEFAULT_TIMEOUT_SEC;
    bool verbose = false;
    
    // Define long options
    static struct option long_options[] = {
        {"timeout", required_argument, 0, 't'},
        {"verbose", no_argument, 0, 'v'},
        {"help", no_argument, 0, 'h'},
        {0, 0, 0, 0}
    };
    
    int opt;
    int option_index = 0;
    
    // Parse command line options
    while ((opt = getopt_long(argc, argv, "t:vh", long_options, &option_index)) != -1) {
        switch (opt) {
            case 't':
                timeout_sec = atoi(optarg);
                if (timeout_sec <= 0) {
                    fprintf(stderr, "Error: Timeout must be a positive integer\n");
                    return EXIT_FAILURE;
                }
                break;
            case 'v':
                verbose = true;
                break;
            case 'h':
                print_usage(argv[0]);
                return EXIT_SUCCESS;
            default:
                print_usage(argv[0]);
                return EXIT_FAILURE;
        }
    }
    
    // Check if we have the required positional arguments
    if (optind + 2 > argc) {
        fprintf(stderr, "Error: Missing required arguments\n");
        print_usage(argv[0]);
        return EXIT_FAILURE;
    }
    
    const char *server_ip = argv[optind];
    const char *cmdfile = argv[optind + 1];
    
    if (verbose) {
        fprintf(stderr, "Server IP: %s\n", server_ip);
        fprintf(stderr, "Commands file: %s\n", cmdfile);
        fprintf(stderr, "Timeout: %d seconds\n", timeout_sec);
    }
    
    // Set up signal handler
    struct sigaction sa;
    sa.sa_handler = signalHandler;
    sigemptyset(&sa.sa_mask);
    sa.sa_flags = 0;
    sigaction(SIGINT, &sa, NULL);
    sigaction(SIGTERM, &sa, NULL);

    // 1) Slurp entire file into memory
    FILE *f = fopen(cmdfile, "r");
    if (!f) { perror("fopen"); return EXIT_FAILURE; }
    fseek(f, 0, SEEK_END);
    long sz = ftell(f);
    fseek(f, 0, SEEK_SET);
    char *buf = malloc(sz + 1);
    if (!buf) { perror("malloc"); fclose(f); return EXIT_FAILURE; }
    fread(buf, 1, sz, f);
    buf[sz] = '\0';
    fclose(f);

    // 2) Parse the simulation file format and extract commands for all drones
    // First line contains simulation parameters - skip it
    char *line = strtok(buf, "\n");
    if (!line) {
        fprintf(stderr, "Error: Empty file or invalid format\n");
        free(buf);
        return EXIT_FAILURE;
    }
    
    // Count the number of drones in the file
    int num_drones = 0;
    char *drone_lines[100]; // Store up to 100 drone command lines
    
    while ((line = strtok(NULL, "\n")) != NULL && !terminationRequested) {
        // Skip empty lines
        if (strlen(line) <= 1) continue;
        
        if (verbose) {
            fprintf(stderr, "Found commands for drone %u: %s\n", num_drones, line);
        }
        drone_lines[num_drones] = strdup(line);
        num_drones++;
        
        if (num_drones >= 100) {
            fprintf(stderr, "Warning: Maximum number of drones (100) reached\n");
            break;
        }
    }
    
    if (num_drones == 0) {
        fprintf(stderr, "Error: No drone commands found in file\n");
        free(buf);
        return EXIT_FAILURE;
    }
    
    if (verbose) {
        fprintf(stderr, "Found %d drones in the simulation file\n", num_drones);
    }
    
    // We don't need the original buffer anymore
    free(buf);
    
    // Store child PIDs for proper cleanup
    pid_t child_pids[100] = {0};
    
    // Use fork() to create a child process for each drone
    for (int drone_id = 0; drone_id < num_drones; drone_id++) {
        pid_t pid = fork();
        
        if (pid < 0) {
            // Fork failed
            perror("fork");
            
            // Kill any children we've already created
            for (int i = 0; i < drone_id; i++) {
                if (child_pids[i] > 0) {
                    kill(child_pids[i], SIGTERM);
                }
            }
            
            // Free resources
            for (int i = 0; i < num_drones; i++) {
                free(drone_lines[i]);
            }
            return EXIT_FAILURE;
        } else if (pid > 0) {
            // Parent process - store the child PID
            child_pids[drone_id] = pid;
            continue;
        } else { // pid == 0
            // Child process - this code is only reached by child processes
            
            // Child process gets a fresh copy of the signal handlers
            struct sigaction sa;
            memset(&sa, 0, sizeof(sa));
            sa.sa_handler = signalHandler;
            sigemptyset(&sa.sa_mask);
            sa.sa_flags = 0;
            sigaction(SIGINT, &sa, NULL);
            sigaction(SIGTERM, &sa, NULL);
            
            // Child process - handle this drone
            if (verbose) {
                fprintf(stderr, "Child process for drone %d started\n", drone_id);
            }
            
            // Parse the drone commands
            // Format: x,y,z,cmd1,arg1,arg2,arg3,cmd2,arg1,...
            char *lines[1000];
            int cmdCount = 0;
            int x, y, z;
            char *rest = drone_lines[drone_id];
            char *token;
            
            // Extract initial position (x,y,z)
            if (sscanf(rest, "%d,%d,%d", &x, &y, &z) != 3) {
                fprintf(stderr, "Error parsing drone position for drone %d\n", drone_id);
                exit(EXIT_FAILURE);
            }
            
            if (verbose) {
                fprintf(stderr, "Drone %d: Initial position (%d,%d,%d)\n", drone_id, x, y, z);
            }
            
            // Make a copy of the line for strtok
            char *line_copy = strdup(rest);
            
            // Skip the first three values (x,y,z position)
            token = strtok(line_copy, ",");
            token = strtok(NULL, ",");
            token = strtok(NULL, ",");
            
            // Process the remaining tokens to form proper commands
            while ((token = strtok(NULL, ",")) != NULL && cmdCount < 1000 && !terminationRequested) {
                if (strcmp(token, "0") == 0) {
                    // MOVE command - need x,y,z values
                    char *x_str = strtok(NULL, ",");
                    char *y_str = strtok(NULL, ",");
                    char *z_str = strtok(NULL, ",");
                    
                    if (x_str && y_str && z_str) {
                        char cmd[256];
                        snprintf(cmd, sizeof(cmd), "0,%s,%s,%s", x_str, y_str, z_str);
                        lines[cmdCount++] = strdup(cmd);
                        if (verbose) {
                            fprintf(stderr, "Drone %d: Added MOVE command: %s\n", drone_id, cmd);
                        }
                    }
                } else if (strcmp(token, "1") == 0) {
                    // ROTATE command - need angle value
                    char *angle = strtok(NULL, ",");
                    
                    if (angle) {
                        char cmd[256];
                        snprintf(cmd, sizeof(cmd), "1,%s", angle);
                        lines[cmdCount++] = strdup(cmd);
                        if (verbose) {
                            fprintf(stderr, "Drone %d: Added ROTATE command: %s\n", drone_id, cmd);
                        }
                    }
                } else if (strcmp(token, "2") == 0) {
                    // WAIT command - need seconds value
                    char *seconds = strtok(NULL, ",");
                    
                    if (seconds) {
                        char cmd[256];
                        snprintf(cmd, sizeof(cmd), "2,%s", seconds);
                        lines[cmdCount++] = strdup(cmd);
                        if (verbose) {
                            fprintf(stderr, "Drone %d: Added WAIT command: %s\n", drone_id, cmd);
                        }
                    }
                }
            }
            
            free(line_copy);

            if (terminationRequested) {
                fprintf(stderr, "Termination requested during command parsing\n");
                for (int i = 0; i < cmdCount; i++) {
                    free(lines[i]);
                }
                exit(EXIT_FAILURE);
            }

            Command *cmds = malloc(sizeof(Command) * cmdCount);
            if (!cmds) { 
                perror("malloc"); 
                for (int i = 0; i < cmdCount; i++) {
                    free(lines[i]);
                }
                exit(EXIT_FAILURE); 
            }
            
            for (int i = 0; i < cmdCount && !terminationRequested; i++) {
                cmds[i] = deserializeCommand(lines[i]);
                free(lines[i]);
            }
            
            if (terminationRequested) {
                fprintf(stderr, "Termination requested during command deserialization\n");
                free(cmds);
                exit(EXIT_FAILURE);
            }

            // 3) Connect to the simulator server
            int sock = socket(AF_INET, SOCK_STREAM, 0);
            if (sock < 0) { 
                perror("socket"); 
                free(cmds); 
                exit(EXIT_FAILURE); 
            }
            
            // Set socket timeout
            struct timeval tv;
            tv.tv_sec = timeout_sec;
            tv.tv_usec = 0;
            if (setsockopt(sock, SOL_SOCKET, SO_RCVTIMEO, &tv, sizeof(tv)) < 0) {
                perror("setsockopt - receive timeout");
                close(sock);
                free(cmds);
                exit(EXIT_FAILURE);
            }
            
            if (setsockopt(sock, SOL_SOCKET, SO_SNDTIMEO, &tv, sizeof(tv)) < 0) {
                perror("setsockopt - send timeout");
                close(sock);
                free(cmds);
                exit(EXIT_FAILURE);
            }
            
            // Socket timeout is already set

            struct sockaddr_in srv = {
                .sin_family = AF_INET,
                .sin_port   = htons(SERVER_PORT)
            };
            if (inet_pton(AF_INET, server_ip, &srv.sin_addr) != 1) {
                fprintf(stderr, "Invalid server IP '%s'\n", server_ip);
                close(sock);
                free(cmds);
                exit(EXIT_FAILURE);
            }

            if (verbose) {
                fprintf(stderr, "Drone %d: Connecting to simulator at %s:%d...\n", drone_id, server_ip, SERVER_PORT);
            }
            
            int connect_result;
            int connect_attempts = 0;
            const int max_connect_attempts = 3;
            
            while (connect_attempts < max_connect_attempts) {
                connect_result = connect(sock, (struct sockaddr *)&srv, sizeof(srv));
                if (connect_result == 0) {
                    break; // Connection successful
                }
                
                // Connection failed
                if (errno != ECONNREFUSED && errno != ETIMEDOUT) {
                    // If error is not connection refused or timeout, don't retry
                    perror("connect");
                    close(sock);
                    free(cmds);
                    exit(EXIT_FAILURE);
                }
                
                connect_attempts++;
                if (connect_attempts < max_connect_attempts) {
                    if (verbose) {
                        fprintf(stderr, "Drone %d: Connection attempt %d failed, retrying...\n", 
                                drone_id, connect_attempts);
                    }
                    sleep(1); // Wait a bit before retrying
                }
            }
            
            if (connect_result < 0) {
                perror("connect");
                close(sock);
                free(cmds);
                exit(EXIT_FAILURE);
            }
            
            if (verbose) {
                fprintf(stderr, "Drone %d: Connected to simulator. Sending %d commands...\n", drone_id, cmdCount);
            }

            // 4) Send each Command, receive corresponding Report
            int successful_commands = 0;
            for (int i = 0; i < cmdCount && !terminationRequested; i++) {
                if (verbose) {
                    fprintf(stderr, "Drone %d: Sending command %d/%d: ", drone_id, i+1, cmdCount);
                    switch (cmds[i].instruction) {
                        case MOVE:
                            fprintf(stderr, "MOVE to (%d,%d,%d)\n", 
                                    cmds[i].argument.coords.x,
                                    cmds[i].argument.coords.y,
                                    cmds[i].argument.coords.z);
                            break;
                        case ROTATE:
                            fprintf(stderr, "ROTATE by %d degrees\n", cmds[i].argument.angle);
                            break;
                        case WAIT:
                            fprintf(stderr, "WAIT for %u seconds\n", cmds[i].argument.seconds);
                            break;
                        default:
                            fprintf(stderr, "Unknown instruction type\n");
                    }
                }
                
                uint32_t netlen = htonl(sizeof(cmds[i]));
                int send_result;
                
                // Send header with retries
                int send_attempts = 0;
                const int max_send_attempts = 3;
                
                while (send_attempts < max_send_attempts) {
                    send_result = send(sock, &netlen, sizeof(netlen), 0);
                    if (send_result >= 0) {
                        break; // Success
                    }
                    
                    // Check if we should retry
                    if (errno == EINTR || errno == EAGAIN || errno == EWOULDBLOCK) {
                        send_attempts++;
                        if (send_attempts < max_send_attempts) {
                            if (verbose) {
                                fprintf(stderr, "Drone %d: Send header attempt %d failed, retrying...\n", 
                                        drone_id, send_attempts);
                            }
                            usleep(100000); // 100ms delay before retry
                            continue;
                        }
                    }
                    
                    // Unrecoverable error or too many retries
                    perror("send header");
                    break;
                }
                
                if (send_result < 0) {
                    break; // Failed to send header
                }
                
                // Send command with retries
                send_attempts = 0;
                while (send_attempts < max_send_attempts) {
                    send_result = send(sock, &cmds[i], sizeof(cmds[i]), 0);
                    if (send_result >= 0) {
                        break; // Success
                    }
                    
                    // Check if we should retry
                    if (errno == EINTR || errno == EAGAIN || errno == EWOULDBLOCK) {
                        send_attempts++;
                        if (send_attempts < max_send_attempts) {
                            if (verbose) {
                                fprintf(stderr, "Drone %d: Send command attempt %d failed, retrying...\n", 
                                        drone_id, send_attempts);
                            }
                            usleep(100000); // 100ms delay before retry
                            continue;
                        }
                    }
                    
                    // Unrecoverable error or too many retries
                    perror("send command");
                    break;
                }
                
                if (send_result < 0) {
                    break; // Failed to send command
                }

                // Receive header with retries
                uint32_t rlen_n;
                int recv_attempts = 0;
                const int max_recv_attempts = 3;
                int recv_result;
                
                while (recv_attempts < max_recv_attempts) {
                    recv_result = recv(sock, &rlen_n, sizeof(rlen_n), 0);
                    if (recv_result > 0) {
                        break; // Success
                    }
                    
                    // Check if we should retry
                    if (errno == EINTR || errno == EAGAIN || errno == EWOULDBLOCK) {
                        recv_attempts++;
                        if (recv_attempts < max_recv_attempts) {
                            if (verbose) {
                                fprintf(stderr, "Drone %d: Receive header attempt %d failed, retrying...\n", 
                                        drone_id, recv_attempts);
                            }
                            usleep(100000); // 100ms delay before retry
                            continue;
                        }
                    }
                    
                    // Unrecoverable error or too many retries
                    if (recv_result == 0) {
                        fprintf(stderr, "Connection closed by server\n");
                    } else {
                        perror("recv header");
                    }
                    break;
                }
                
                if (recv_result <= 0) {
                    break; // Failed to receive header
                }
                
                uint32_t rlen = ntohl(rlen_n);
                if (rlen != sizeof(Report)) {
                    fprintf(stderr, "Drone %d: Invalid report size: expected %zu, got %u\n", drone_id, sizeof(Report), rlen);
                    break;
                }

                // Receive report with retries
                Report rpt;
                recv_attempts = 0;
                
                while (recv_attempts < max_recv_attempts) {
                    recv_result = recv(sock, &rpt, sizeof(rpt), 0);
                    if (recv_result > 0) {
                        break; // Success
                    }
                    
                    // Check if we should retry
                    if (errno == EINTR || errno == EAGAIN || errno == EWOULDBLOCK) {
                        recv_attempts++;
                        if (recv_attempts < max_recv_attempts) {
                            if (verbose) {
                                fprintf(stderr, "Drone %d: Receive report attempt %d failed, retrying...\n", 
                                        drone_id, recv_attempts);
                            }
                            usleep(100000); // 100ms delay before retry
                            continue;
                        }
                    }
                    
                    // Unrecoverable error or too many retries
                    if (recv_result == 0) {
                        fprintf(stderr, "Drone %d: Connection closed by server while receiving report\n", drone_id);
                    } else {
                        perror("recv report");
                    }
                    break;
                }
                
                if (recv_result <= 0) {
                    break; // Failed to receive report
                }
                
                // Verify the drone ID in the report matches our drone ID
                if (rpt.droneID != (unsigned int)drone_id) {
                    fprintf(stderr, "Drone %d: Warning - Received report for drone %u instead\n", 
                            drone_id, rpt.droneID);
                }
                
                successful_commands++;
                
                // Always print the position report
                printf("Drone %u @ (%d,%d,%d)\n",
                        rpt.droneID,
                        rpt.currentPosition.x,
                        rpt.currentPosition.y,
                        rpt.currentPosition.z);
            }

            if (verbose) {
                fprintf(stderr, "Drone %d: Test completed: %d/%d commands executed successfully\n", 
                        drone_id, successful_commands, cmdCount);
            }
            
            close(sock);
            free(cmds);
            exit((successful_commands == cmdCount) ? EXIT_SUCCESS : EXIT_FAILURE);
        }
    }
    
    // Parent process - wait for all child processes to complete
    for (int i = 0; i < num_drones; i++) {
        free(drone_lines[i]);
    }
    
    // Setup signal handlers for the parent process
    struct sigaction parent_sa;
    memset(&parent_sa, 0, sizeof(parent_sa));
    parent_sa.sa_handler = signalHandler;
    sigemptyset(&parent_sa.sa_mask);
    parent_sa.sa_flags = 0;
    sigaction(SIGINT, &parent_sa, NULL);
    sigaction(SIGTERM, &parent_sa, NULL);
    
    // Wait for all child processes to finish
    int status;
    pid_t wpid;
    int children_left = num_drones;
    int exit_status = EXIT_SUCCESS;
    
    while (children_left > 0) {
        wpid = wait(&status);
        if (wpid == -1) {
            if (errno == EINTR) {
                // Interrupted by signal, check if termination was requested
                if (terminationRequested) {
                    // Kill all remaining children
                    for (int i = 0; i < num_drones; i++) {
                        if (child_pids[i] > 0) {
                            kill(child_pids[i], SIGTERM);
                        }
                    }
                    exit_status = EXIT_FAILURE;
                    break;
                }
                continue; // Try waiting again
            } else {
                perror("wait");
                exit_status = EXIT_FAILURE;
                break;
            }
        }
        children_left--;
        
        if (WIFEXITED(status)) {
            if (verbose) {
                fprintf(stderr, "Child process exited with status %d\n", WEXITSTATUS(status));
            }
            // If any child exits with failure, mark the overall process as failed
            if (WEXITSTATUS(status) != EXIT_SUCCESS) {
                exit_status = EXIT_FAILURE;
            }
        } else if (WIFSIGNALED(status)) {
            fprintf(stderr, "Child process killed by signal %d\n", WTERMSIG(status));
            exit_status = EXIT_FAILURE;
        }
    }
    
    // If we were terminated, make sure we've killed all children
    if (terminationRequested) {
        for (int i = 0; i < num_drones; i++) {
            if (child_pids[i] > 0) {
                kill(child_pids[i], SIGTERM);
            }
        }
        exit_status = EXIT_FAILURE;
    }
    
    return exit_status;
}
