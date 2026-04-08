package MultithreadedSocketProgramming;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class ServerThread extends Thread {
    private int clientID;
    private Socket socket;

    ServerThread(int clientID, Socket socket) {
        this.clientID = clientID;
        this.socket = socket;
    }

    public void run() {
        try (Scanner reader = new Scanner(socket.getInputStream());
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {
            System.out.println("Client #" + clientID + "connected from " + socket.getInetAddress() + ":" + socket.getPort());

            while (reader.hasNextLine()) {
                String text = reader.nextLine();
                System.out.println("Client #" + "says: " + text);

                if (text.equalsIgnoreCase("bye")) {
                    writer.println("Termination request accepted from Client #" + clientID);
                    break;
                } else {
                    writer.println("Received message from Client #" + clientID);
                }
            }
            System.out.println("Client #" + clientID + "disconnected from" + socket.getInetAddress() + ":" + socket.getPort());
            socket.close();

        } catch (IOException e) {
            System.err.println("Error at ServerThread -");
        }
    }
}

class Server {
    public static void main(String[] args) {
        int port = 6000;
        int nextClientID = 0;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listenning on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();

                new ServerThread(nextClientID++, socket).start();
            }

        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}
