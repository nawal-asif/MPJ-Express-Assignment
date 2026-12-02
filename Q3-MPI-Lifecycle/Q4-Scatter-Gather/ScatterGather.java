import mpi.*;

public class ScatterGather {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 4) {
            if (rank == 0) {
                System.out.println("Run with exactly 4 processes.");
            }
            MPI.Finalize();
            return;
        }

        int[] sendData = new int[16];
        int[] localData = new int[4];
        int[] gatheredData = new int[16];

        if (rank == 0) {
            for (int i = 0; i < 16; i++) {
                sendData[i] = i + 1;
            }

            System.out.println("Original Array:");
            for (int value : sendData) {
                System.out.print(value + " ");
            }
            System.out.println();
        }

        // Distribute 4 integers to each process
        MPI.COMM_WORLD.Scatter(
            sendData, 0, 4, MPI.INT,
            localData, 0, 4, MPI.INT,
            0
        );

        // Double each received integer
        for (int i = 0; i < 4; i++) {
            localData[i] = localData[i] * 2;
        }

        System.out.println(
            "Process " + rank + " processed its data."
        );

        // Collect results at Process 0
        MPI.COMM_WORLD.Gather(
            localData, 0, 4, MPI.INT,
            gatheredData, 0, 4, MPI.INT,
            0
        );

        if (rank == 0) {
            System.out.println("Gathered Array:");

            for (int value : gatheredData) {
                System.out.print(value + " ");
            }

            System.out.println();
        }

        MPI.Finalize();
    }
}
