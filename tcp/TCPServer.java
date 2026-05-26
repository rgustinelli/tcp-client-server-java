package tcp;

import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class TCPServer {

    public static void main(String[] args) {

        // Automatically closes the server socket when the application ends
        try (ServerSocket serverSocket = new ServerSocket(9000)) {

            System.out.println("TCP Server is running on port 9000...");

            while (true) {

                System.out.println("Waiting for client connection...");

                // Accepts a new client connection
                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "Connection established from: "
                                + clientSocket.getInetAddress()
                );

                // Creates a dedicated thread for the connected client
                Thread clientThread =
                        new Thread(new ClientHandler(clientSocket));

                clientThread.start();
            }

        } catch (IOException e) {

            System.out.println("Server error occurred.");

            e.printStackTrace();
        }
    }
}

// Handles communication with a single client
class ClientHandler implements Runnable {

    private final Socket clientSocket;

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {

        try (

                // Reads messages received from the client
                BufferedReader clientReader =
                        new BufferedReader(
                                new InputStreamReader(
                                        clientSocket.getInputStream(),
                                        StandardCharsets.UTF_8
                                )
                        );

                // Sends responses back to the client
                DataOutputStream clientWriter =
                        new DataOutputStream(
                                clientSocket.getOutputStream()
                        )

        ) {

            while (true) {

                String message = clientReader.readLine();

                // Ends communication if the client disconnects
                if (message == null) {

                    System.out.println(
                            "Client disconnected: "
                                    + clientSocket.getRemoteSocketAddress()
                    );

                    break;
                }

                // Ends communication if the client sends "bye"
                if (message.equalsIgnoreCase("bye")) {

                    System.out.println(
                            "Client closed the connection: "
                                    + clientSocket.getRemoteSocketAddress()
                    );

                    break;
                }

                System.out.println(
                        "FROM "
                                + clientSocket.getRemoteSocketAddress()
                                + ": "
                                + message
                );

                // Converts the message to uppercase
                String response = message.toUpperCase();

                // Sends the response to the client
                clientWriter.writeBytes(response + "\n");
            }

        } catch (IOException e) {

            System.out.println(
                    "Connection error with client: "
                            + clientSocket.getRemoteSocketAddress()
            );

            e.printStackTrace();

        } finally {

            try {

                // Closes the client socket
                clientSocket.close();

            } catch (IOException e) {

                System.out.println("Failed to close client socket.");

                e.printStackTrace();
            }
        }
    }
}
