#include "common.h"
#include "simulation.h"
#include "signals.h"

int main(int argc, char *argv[]) {
  // Set up signal handlers
  setupSignalHandlers();
  setbuf(stdout, NULL);

  // Check command line arguments
  if (argc != 2) {
    fprintf(stderr, "Usage: %s <simulation_file>\n", argv[0]);
    return EXIT_FAILURE;
  }

  // Run simulation with provided file
  runSimulation(argv[1]);

  return EXIT_SUCCESS;
}