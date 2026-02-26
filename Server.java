
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static void main(String[] args) {
        Database db = new Database();
        int port = 6379;

        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Mini-Redis is listening in the " + port + " port...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("A client is connected! IP: " + clientSocket.getInetAddress());

                ClientHandler waiter = new ClientHandler(clientSocket, db);

                Thread workSpace = new Thread(waiter);
                workSpace.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
