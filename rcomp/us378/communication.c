#include "communication.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>

// Function to deserialize a string into a command structure
Command deserializeCommand(const char *str) {
  Command command = {0};  // Initialize command to zeros

  if (str == NULL || strlen(str) < 1) {
    fprintf(stderr, "Invalid command: empty string\n");
    return command;  // Return empty command instead of exiting
  }

  // Parse based on first character which indicates instruction type
  if (str[0] == '0') {
    // MOVE instruction (0,x,y,z)
    command.instruction = MOVE;
    int result = sscanf(str, "0,%d,%d,%d", &command.argument.coords.x,
                        &command.argument.coords.y, &command.argument.coords.z);
    if (result != 3) {
      fprintf(stderr, "Invalid MOVE command format: '%s' (parsed %d values)\n", str, result);
    }
  } else if (str[0] == '1') {
    // ROTATE instruction (1,angle)
    command.instruction = ROTATE;
    int result = sscanf(str, "1,%d", &command.argument.angle);
    if (result != 1) {
      fprintf(stderr, "Invalid ROTATE command format: '%s' (parsed %d values)\n", str, result);
    }
  } else if (str[0] == '2') {
    // WAIT instruction (2,seconds)
    command.instruction = WAIT;
    int result = sscanf(str, "2,%u", &command.argument.seconds);
    if (result != 1) {
      fprintf(stderr, "Invalid WAIT command format: '%s' (parsed %d values)\n", str, result);
    }
  } else {
    // Invalid instruction format
    fprintf(stderr, "Invalid command format: '%s' (unknown instruction type '%c')\n",
            str, str[0]);
  }
  return command;
}

// Function to serialize a command structure into a string
char* serializeCommand(const Command *cmd) {
  if (cmd == NULL) {
    return NULL;
  }
  
  // Allocate a buffer large enough for any command type
  char *buffer = malloc(64); // Should be enough for any command
  if (!buffer) {
    perror("malloc");
    return NULL;
  }
  
  switch (cmd->instruction) {
    case MOVE:
      sprintf(buffer, "0,%d,%d,%d", 
              cmd->argument.coords.x,
              cmd->argument.coords.y,
              cmd->argument.coords.z);
      break;
    case ROTATE:
      sprintf(buffer, "1,%d", cmd->argument.angle);
      break;
    case WAIT:
      sprintf(buffer, "2,%u", cmd->argument.seconds);
      break;
    default:
      sprintf(buffer, "INVALID");
      break;
  }
  
  return buffer;
}

// Function to serialize a report structure into a string
char* serializeReport(const Report *rpt) {
  if (rpt == NULL) {
    return NULL;
  }
  
  // Allocate a buffer large enough for the report
  char *buffer = malloc(128); // Should be enough for a report
  if (!buffer) {
    perror("malloc");
    return NULL;
  }
  
  sprintf(buffer, "RPT,%u,%d,%d,%d,%d", 
          rpt->droneID,
          rpt->currentPosition.x,
          rpt->currentPosition.y,
          rpt->currentPosition.z,
          rpt->angle);
  
  return buffer;
}

// Function to deserialize a string into a report structure
Report deserializeReport(const char *str) {
  Report report = {0}; // Initialize report to zeros
  
  if (str == NULL || strlen(str) < 1) {
    fprintf(stderr, "Invalid report: empty string\n");
    return report;
  }
  
  // Check if it starts with "RPT,"
  if (strncmp(str, "RPT,", 4) != 0) {
    fprintf(stderr, "Invalid report format: '%s' (should start with 'RPT,')\n", str);
    return report;
  }
  
  int result = sscanf(str, "RPT,%u,%d,%d,%d,%d", 
                      &report.droneID,
                      &report.currentPosition.x,
                      &report.currentPosition.y,
                      &report.currentPosition.z,
                      &report.angle);
  
  if (result != 5) {
    fprintf(stderr, "Invalid report format: '%s' (parsed %d values, expected 5)\n", str, result);
  }
  
  return report;
}