# Compiler and flags
CC = gcc
CFLAGS = -Wall -Wextra -pedantic -g3 -fsanitize=undefined -Wconversion -fsanitize=address

# Source files and object files
SOURCES = main.c simulation.c drone.c communication.c signals.c threads.c server.c
OBJECTS = $(SOURCES:.c=.o)

# Header files
HEADERS = common.h simulation.h drone.h communication.h signals.h threads.h

# Executable name
TARGET = drone_simulation

# Default target
all: $(TARGET)

# Rule for linking
$(TARGET): $(OBJECTS)
	$(CC) $(CFLAGS) -o $@ $^

# Rule for compiling source files
%.o: %.c $(HEADERS)
	$(CC) $(CFLAGS) -c $< -o $@

# Clean up
clean:
	rm -f $(OBJECTS) $(TARGET)

# Run the program with a simulation file (if specified with the added argument FILE=<filename>)
run: $(TARGET)
	./$(TARGET) $(FILE)

check:
	cppcheck --enable=all --platform=unix64 --suppress=missingIncludeSystem:* --check-level=exhaustive .

# Phony targets
.PHONY: all clean run check
