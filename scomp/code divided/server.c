#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <errno.h>
#include "simulation.h"

#define BUFFER_SIZE 1024
#define PORT 8080

int server_run() {
    int server_fd, client_fd;
    struct sockaddr_in address;
    int opt = 1;
    int addrlen = sizeof(address);
    char buffer[BUFFER_SIZE] = {0};
    ssize_t bytes_read;

    const char *input = "temp_simulation_file.txt";
    const char *report_file = "finalReport.txt";

    if ((server_fd = socket(AF_INET, SOCK_STREAM, 0)) == 0) {
        perror("socket failed");
        return -1;
    }

    if (setsockopt(server_fd, SOL_SOCKET, SO_REUSEADDR | SO_REUSEPORT, &opt, sizeof(opt))) {
        perror("setsockopt");
        close(server_fd);
        return -1;
    }

    address.sin_family = AF_INET;
    address.sin_addr.s_addr = INADDR_ANY;
    address.sin_port = htons(PORT);

    if (bind(server_fd, (struct sockaddr *)&address, sizeof(address)) < 0) {
        perror("bind failed");
        close(server_fd);
        return -1;
    }

    if (listen(server_fd, 3) < 0) {
        perror("listen");
        close(server_fd);
        return -1;
    }

    printf("Server listening on port %d...\n", PORT);

    if ((client_fd = accept(server_fd, (struct sockaddr *)&address, (socklen_t *)&addrlen)) < 0) {
        perror("accept");
        close(server_fd);
        return -1;
    }

    FILE *fp = fopen(input, "wb");
    if (fp == NULL) {
        perror("fopen");
        close(client_fd);
        close(server_fd);
        return -1;
    }

    while ((bytes_read = read(client_fd, buffer, BUFFER_SIZE)) > 0) {
        size_t bytes_to_write = (size_t)bytes_read;
        if (fwrite(buffer, 1, bytes_to_write, fp) != bytes_to_write) {
            perror("fwrite");
            fclose(fp);
            close(client_fd);
            close(server_fd);
            return -1;
        }
    }

    if (bytes_read < 0) {
        perror("read");
        fclose(fp);
        close(client_fd);
        close(server_fd);
        return -1;
    }

    fclose(fp);
    printf("Simulation file received and saved to '%s'.\n", input);

    printf("Running simulation with file '%s'...\n", input);
    runSimulation(input);

    FILE *report = fopen(report_file, "r");
    if (!report) {
        perror("fopen finalReport.txt");
        close(client_fd);
        close(server_fd);
        return -1;
    }

    size_t bytes_read_unsigned;
    while ((bytes_read_unsigned = fread(buffer, 1, BUFFER_SIZE, report)) > 0) {
        ssize_t bytes_sent = send(client_fd, buffer, bytes_read_unsigned, 0);
        if (bytes_sent < 0) {
            perror("send");
            break;
        }
    }

    printf("Final report sent.\n");

    fclose(report);
    remove(input);
    close(client_fd);
    close(server_fd);

    return 0;
}
