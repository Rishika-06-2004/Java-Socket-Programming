package BasicSocket;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class Server {
    static void main(String[] args) {
        int port = 6000;
        try (ServerSocket serverSocket = new ServerSocket(port)) {  //Server  creation
            System.out.println("Server is listening on port " + port);
            System.out.println("Server waiting for clients..");

            try (Socket socket = serverSocket.accept()) { //server connect with client
                System.out.println("Client connected");

                Scanner reader = new Scanner(socket.getInputStream());
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true); //for writing in client side

                while (reader.hasNextLine()) {
                    String text = reader.nextLine();
                    System.out.println("Client message : " + text);

                    if (text.equalsIgnoreCase("bye")) {
                        writer.println("Termination request accepted");
                        break;
                    } else {
                        writer.println("Received");
                    }
                }

                reader.close();
                writer.close();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
