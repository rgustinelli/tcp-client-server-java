package tcp;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class TCPClient {

    public static void main(String[] args) throws Exception {

        // Connects to the server on localhost port 9000
        Socket clientSocket = new Socket("localhost", 9000);

        // Sends data to the server
        DataOutputStream serverWriter =
                new DataOutputStream(clientSocket.getOutputStream());

        // Reads responses from the server
        BufferedReader serverReader =
                new BufferedReader(
                        new InputStreamReader(
                                clientSocket.getInputStream(),
                                StandardCharsets.UTF_8
                        )
                );

        // Reads user input from keyboard
        BufferedReader userInput =
                new BufferedReader(
                        new InputStreamReader(
                                System.in,
                                StandardCharsets.UTF_8
                        )
                );

        System.out.println("Connected to the TCP server.");
        System.out.println("Type a message or 'bye' to disconnect.");

        while (true) {

            String message = userInput.readLine().trim();

            // Ends the client connection
            if (message.equalsIgnoreCase("bye")) {

                serverWriter.writeBytes("bye\n");

                System.out.println("Disconnected from server.");

                break;
            }

            // Sends message to the server
            serverWriter.writeBytes(message + "\n");

            // Receives server response
            String response = serverReader.readLine();

            System.out.println("SERVER RESPONSE: " + response);
        }

        // Closes the socket connection
        clientSocket.close();
    }
}
