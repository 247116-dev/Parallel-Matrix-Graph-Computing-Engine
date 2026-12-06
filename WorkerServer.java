import java.io.*;
import java.net.*;
public class WorkerServer {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Worker Ready! Waiting for Master on port 5000...");

        while (true) {
            Socket socket = server.accept();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());

            Matrix A = (Matrix) in.readObject();
            Matrix B = (Matrix) in.readObject();

            Matrix result = MatrixOperations.multiplySequential(A, B);
            out.writeObject(result);

            socket.close();
            System.out.println("Calculation finished and sent back to Master!");
        }
    }
}