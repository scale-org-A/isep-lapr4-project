#include "signals.h"

volatile sig_atomic_t terminationRequested = 0;

// Signal handler function
void signalHandler(int signal) {
  if (signal == SIGINT || signal == SIGTERM) {
    // Set termination flag on interrupt or terminate signals
    terminationRequested = 1;
  }
  if (signal == SIGUSR1) {
    // Handle collision signal by printing warning
    write(STDERR_FILENO, "WARNING: A collision has been detected!\n",
          sizeof("WARNING: A collision has been detected!\n") - 1);
  }
}

// Set up signal handlers for main process
void setupSignalHandlers() {
  struct sigaction sa;
  memset(&sa, 0, sizeof(sa));
  sa.sa_handler = signalHandler;
  sigaction(SIGINT, &sa, NULL);
  sigaction(SIGTERM, &sa, NULL);
}