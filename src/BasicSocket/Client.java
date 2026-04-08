package BasicSocket;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 6000)) {
            Scanner reader = new Scanner(socket.getInputStream());
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            Scanner input = new Scanner(System.in);
            System.out.println("Send messages to the server!!");
            System.out.println("Type your msg --");

            while (true) {
                String msg = input.nextLine();
                writer.println(msg);

                String response = reader.nextLine();
                System.out.println("Server Response : " + response);

                if (msg.equalsIgnoreCase("bye")) {
                    break;
                }
            }

            reader.close();
            writer.close();
            input.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}



