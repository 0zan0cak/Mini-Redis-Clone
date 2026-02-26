
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private final Socket clientSocket;
    private final Database db;

    public ClientHandler(Socket socket, Database db) {
        this.clientSocket = socket;
        this.db = db;
    }

    @Override
    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer = new PrintWriter(clientSocket.getOutputStream(), true);

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");

                switch (parts[0].toUpperCase()) {
                    case "SET" -> {
                        if (parts.length >= 3) {
                            writer.println(db.set(parts[1], parts[2]));
                        } else {
                            writer.println("ERROR: Set command expects 2 parameters (SET <KEY> <VAL>)");
                        }
                    }
                    case "GET" -> {
                        if (parts.length >= 2) {
                            writer.println(db.get(parts[1]));
                        } else {
                            writer.println("ERROR: Get command expects 1 parameter (GET <KEY>)");
                        }
                    }
                    case "DELETE" -> {
                        if (parts.length >= 2) {
                            writer.println(db.delete(parts[1]));
                        } else {
                            writer.println("ERROR: Delete command expects 1 parameter (Delete <KEY>)");
                        }
                    }
                    case "SAVE" -> {
                        writer.println(db.save());
                    }
                    default ->
                        writer.println("ERROR: Unknown command");
                }
            }

        } catch (IOException e) {
            System.out.println("A client disconnected or an error occurred: " + e.getMessage());
        }
    }
}
