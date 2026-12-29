/* communication.h */
#ifndef COMMUNICATION_H
#define COMMUNICATION_H

#include "common.h"

// Function to deserialize a string into a command structure
Command deserializeCommand(const char *str);

// Function to serialize a command structure into a string
// Returns a dynamically allocated string that must be freed by the caller
char* serializeCommand(const Command *cmd);

// Function to serialize a report structure into a string
// Returns a dynamically allocated string that must be freed by the caller
char* serializeReport(const Report *rpt);

// Function to deserialize a string into a report structure
Report deserializeReport(const char *str);

#endif // COMMUNICATION_H
