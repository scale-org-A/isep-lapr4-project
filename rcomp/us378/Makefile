# Compiler and flags
CC = gcc
CFLAGS = -Wall -Wextra -pedantic -g3 -fsanitize=undefined -Wconversion -fsanitize=address
LDFLAGS = -pthread

# Source files and object files for drone simulation
SIM_SOURCES = main.c simulation.c drone.c communication.c signals.c threads.c
SIM_OBJECTS = $(SIM_SOURCES:.c=.o)

# Source files for simulator server
SIMULATOR_SOURCES = simulator.c simulation.c drone.c communication.c signals.c threads.c
SIMULATOR_OBJECTS = $(SIMULATOR_SOURCES:.c=.o)

# Source files for drone runner client
DRONE_RUNNER_SOURCES = drone_runner.c communication.c
DRONE_RUNNER_OBJECTS = $(DRONE_RUNNER_SOURCES:.c=.o)

# Header files
HEADERS = common.h simulation.h drone.h communication.h signals.h threads.h

# Executable names
SIM_TARGET = drone_simulation
SIMULATOR_TARGET = simulator
DRONE_RUNNER_TARGET = drone_runner

# Default target builds all executables
all: $(SIM_TARGET) $(SIMULATOR_TARGET) $(DRONE_RUNNER_TARGET)

# Rule for linking drone simulation
$(SIM_TARGET): $(SIM_OBJECTS)
	$(CC) $(CFLAGS) $(LDFLAGS) -o $@ $^

# Rule for linking simulator server
$(SIMULATOR_TARGET): $(SIMULATOR_OBJECTS)
	$(CC) $(CFLAGS) $(LDFLAGS) -o $@ $^

# Rule for linking drone runner client
$(DRONE_RUNNER_TARGET): $(DRONE_RUNNER_OBJECTS)
	$(CC) $(CFLAGS) $(LDFLAGS) -o $@ $^

# Rule for compiling source files
%.o: %.c $(HEADERS)
	$(CC) $(CFLAGS) -c $< -o $@

# Clean up
clean:
	rm -f *.o $(SIM_TARGET) $(SIMULATOR_TARGET) $(DRONE_RUNNER_TARGET)

# Run the drone simulation with a simulation file
run-sim: $(SIM_TARGET)
	./$(SIM_TARGET) $(FILE)

# Run the simulator in server mode
run-server: $(SIMULATOR_TARGET)
	./$(SIMULATOR_TARGET) --server

# Run the drone runner client (requires SERVER_IP and CMD_FILE arguments)
run-client: $(DRONE_RUNNER_TARGET)
	./$(DRONE_RUNNER_TARGET) $(SERVER_IP) $(CMD_FILE)

check: 
	cppcheck --enable=all --platform=unix64 --suppress=missingIncludeSystem:* --check-level=exhaustive .

# Phony targets
.PHONY: all clean run-sim run-server run-client check
