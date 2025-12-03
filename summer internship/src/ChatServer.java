import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    static ArrayList<PrintWriter> clientWriters = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(6000);
            System.out.println("Chat Server started on port 5000...");

            while (true) {
                Socket client = server.accept();
                System.out.println("New Client Connected!");

                PrintWriter out = new PrintWriter(client.getOutputStream(), true);
                clientWriters.add(out);

                // Thread for each client
                new Thread(new ClientHandler(client)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {

        Socket client;
        BufferedReader in;

        ClientHandler(Socket clientSocket) {
            try {
                this.client = clientSocket;
                in = new BufferedReader(new InputStreamReader(client.getInputStream()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void run() {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {

                    // Broadcast to all clients
                    for (PrintWriter writer : ChatServer.clientWriters) {
                        writer.println(msg);
                    }
                }
            } catch (Exception e) {
                System.out.println("A client disconnected.");
            }
        }
    }
}
