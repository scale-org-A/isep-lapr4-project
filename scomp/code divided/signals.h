#ifndef SIGNALS_H
#define SIGNALS_H

#include "common.h"

// Signal handler function
void signalHandler(int signal);

// Set up signal handlers for main process
void setupSignalHandlers();

#endif // SIGNALS_H