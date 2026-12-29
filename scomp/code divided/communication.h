/* communication.h */
#ifndef COMMUNICATION_H
#define COMMUNICATION_H

#include "common.h"

// Function to deserialize a string into a command structure
Command deserializeCommand(const char *str);

#endif // COMMUNICATION_H
