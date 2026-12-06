import java.io.*;
import java.net.*;
public class MasterClient {
    public static Matrix sendToWorker(Matrix A, Matrix B, String ip, int port) throws Exception {
        Socket socket = new Socket(ip, port);
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        out.writeObject(A);
        out.writeObject(B);

        Matrix result = (Matrix) in.readObject();
        socket.close();
        return result;
    }
}