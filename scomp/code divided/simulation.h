#ifndef SIMULATION_H
#define SIMULATION_H

#include "common.h"

// Global simulation pointer
extern Simulation *sim;

// Function to clean up simulation resources
void cleanupSimulation(Simulation *sim);

// Main simulation function
void runSimulation(const char *filename);

void generateFinalReport(const char *filename);

#endif // SIMULATION_H