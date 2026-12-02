# Q3 - MPI Lifecycle and PingPong

## Objective
To understand MPI lifecycle and point-to-point communication using MPJ Express.

## MPI Lifecycle
1. MPI.Init() initializes the MPI environment.
2. MPI.COMM_WORLD defines the communicator.
3. Rank() identifies each process.
4. Size() returns the total number of processes.
5. Send() sends data to another process.
6. Recv() receives data from another process.
7. MPI.Finalize() terminates the MPI environment.

## PingPong Program
The program uses two processes.

- Process 0 initializes the counter to 0 and sends it to Process 1.
- Process 1 receives and increments the counter.
- Process 1 sends the updated counter back.
- This continues until the counter reaches 10.
- Both processes finalize MPI.

## Expected Result
The counter increases from 0 to 10 through communication between two processes.

# Q4 - MPI Scatter and Gather

## Objective
To demonstrate collective communication using MPJ Express.

## Scatter
Process 0 distributes an array of 16 integers among 4 processes.
Each process receives 4 integers.

## Processing
Each process doubles its received integers.

## Gather
The processed values are collected back at Process 0.

## Expected Output
2 4 6 8 10 12 14 16 18 20 22 24 26 28 30 32