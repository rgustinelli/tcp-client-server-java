# Java TCP Multi-Client Server

A simple Java TCP client-server application with multi-threading support.

The server accepts multiple client connections simultaneously using threads.  
Clients can send text messages to the server, which responds with the same message converted to uppercase.

---

## Technologies

- Java
- TCP Sockets
- Multi-threading
- ServerSocket
- Socket
- UTF-8 Encoding

---

## Project Structure

```text
tcp-multiclient-server/
│
├── README.md
├── .gitignore
└── tcp/
    ├── TCPClient.java
    └── TCPServer.java
```

---

## Features

- TCP client-server communication
- Multi-client support
- Dedicated thread for each connected client
- Uppercase message processing
- Continuous communication loop
- UTF-8 encoding
- Connection handling
- Graceful client disconnection

---

## How to Compile

Open the terminal in the project root directory and run:

```bash
javac tcp/*.java
```

---

## How to Run

Start the server:

```bash
java tcp.TCPServer
```

Open another terminal and run the client:

```bash
java tcp.TCPClient
```

You can run multiple clients simultaneously.

---

## Example

Client Input:

```text
hello server
```

Server Response:

```text
HELLO SERVER
```

Disconnect command:

```text
bye
```

---

## How It Works

1. The server starts and listens on port `9000`.
2. A client connects to the server.
3. The server creates a dedicated thread for the connected client.
4. The client sends messages to the server.
5. The server converts the messages to uppercase.
6. The processed message is sent back to the client.
7. The connection closes when the client sends `bye`.

---

## Notes

- The application uses TCP communication.
- The server supports multiple simultaneous clients.
- The default server port is `9000`.
- The server runs continuously until manually terminated.

---

## Author

Rodrigo Secundo  
Computer Science Student  
GitHub: [@rgustinelli](https://github.com/rgustinelli)