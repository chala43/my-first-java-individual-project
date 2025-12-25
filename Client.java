import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
        try {
            // create server socket at port 5000
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            // wait for client connection
            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            // input stream to read client message
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            // output stream to send message to client
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            // keyboard input for server user
            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String clientMsg, serverMsg;

            // chat loop
            while (true) {
                clientMsg = in.readLine();
                if (clientMsg.equalsIgnoreCase("bye")) {
                    System.out.println("Client ended the chat.");
                    break;
                }
                System.out.println("Client: " + clientMsg);

                System.out.print("Server: ");
                serverMsg = keyboard.readLine();
                out.println(serverMsg);

                if (serverMsg.equalsIgnoreCase("bye")) {
                    break;
                }
            }

            socket.close();
            serverSocket.close();
            System.out.println("Server closed.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
