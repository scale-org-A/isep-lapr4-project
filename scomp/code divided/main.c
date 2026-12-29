#include "common.h"
#include "simulation.h"
#include "signals.h"
#include <stdio.h>
#include <stdlib.h>

int server_run();

int main(int argc, char *argv[]) {
    setupSignalHandlers();
    setbuf(stdout, NULL);

    if (argc == 2) {
        runSimulation(argv[1]);
    } else {
        int server_status = server_run();
        if (server_status != 0) {
            fprintf(stderr, "Server encountered an error. Exiting.\n");
            return EXIT_FAILURE;
        }
        }
    return EXIT_SUCCESS;
}
