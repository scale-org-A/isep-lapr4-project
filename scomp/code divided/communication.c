#include "communication.h"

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