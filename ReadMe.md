# Single-Threaded Java Server-Client Project

## Overview
This is a basic learning project for understanding backend development in Java. It demonstrates fundamental concepts of network programming by implementing a simple single-threaded server-client architecture using Java sockets.

## Project Structure
```
SingleThreaded/
├── Server.java      # Basic single-threaded TCP server
├── Client.java      # TCP client that connects to the server
└── README.md        # This file
```

## Features

### Server (Server.java)
- **TCP Server**: Listens on port `8010` for incoming client connections
- **Connection Handling**: Accepts a single client connection at a time
- **Socket Communication**: Exchanges messages with connected clients
- **Timeout Management**: Implements socket timeout (10 seconds) to handle idle connections
- **Error Logging**: Logs errors to `server_errors.log` for debugging
- **Infinite Loop**: Continuously listens for new connections (blocking/single-threaded)

### Client (Client.java)
- **TCP Client**: Connects to the server at `localhost:8010`
- **Message Exchange**: Sends and receives messages from the server
- **Socket Communication**: Uses BufferedReader and PrintWriter for I/O operations
- **Error Logging**: Logs errors to `client_errors.log` for debugging
- **Resource Cleanup**: Properly closes all streams and sockets

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line/Terminal access
- Port 8010 must be available on your system

### Step 1: Compile the Programs
Open a terminal in the project directory and run:
```bash
javac Server.java Client.java
```

### Step 2: Start the Server
In one terminal, run:
```bash
java Server
```
Expected output:
```
Server listening on port: 8010
```

### Step 3: Run the Client
In another terminal, run:
```bash
java Client
```
Expected output:
```
Response from server:
Hello from server
```

### Server Terminal Output
After client connects, the server will display:
```
Server listening on port: 8010
Connection accepted from client: /127.0.0.1:xxxxx
Server listening on port: 8010
```

## How It Works

### Server Flow
1. Creates a `ServerSocket` listening on port 8010
2. Sets a socket timeout of 10 seconds
3. Enters an infinite loop waiting for client connections
4. When a client connects:
   - Accepts the connection
   - Creates input/output streams to communicate with the client
   - Sends "Hello from server" message
   - Closes the connection and waits for the next client
5. If any error occurs, it's logged to `server_errors.log`

### Client Flow
1. Resolves the server address (`localhost`)
2. Creates a socket connection to `localhost:8010`
3. Creates output stream to send messages
4. Creates input stream to receive messages
5. Sends "Hello from client" message to the server
6. Receives and prints the server's response
7. Closes all streams and the socket
8. If any error occurs, it's logged to `client_errors.log`

## Key Concepts Covered

### 1. **Socket Programming**
   - Creating server sockets (`ServerSocket`)
   - Creating client sockets (`Socket`)
   - Establishing TCP connections

### 2. **I/O Streams**
   - `InputStream` and `OutputStream` for byte-level communication
   - `PrintWriter` for writing text data
   - `BufferedReader` for reading text data
   - `InputStreamReader` for converting bytes to characters

### 3. **Client-Server Architecture**
   - Basic request-response pattern
   - Connection acceptance and handling
   - Resource management (closing streams and sockets)

### 4. **Error Handling**
   - Try-catch-finally blocks
   - Exception logging
   - Socket timeout configuration

### 5. **Networking Basics**
   - Port binding and listening
   - Socket communication
   - InetAddress resolution

## Limitations of Single-Threaded Design

This implementation has important limitations:
- **Blocking**: The server can only handle one client at a time
- **Sequential Processing**: Other clients must wait for the current client to finish
- **No Concurrency**: Ideal for learning, not for production use
- **Scalability**: Cannot handle multiple simultaneous connections

## Future Improvements

For a production-ready system, consider:
1. **Multi-threaded Server**: Use threads to handle multiple clients concurrently
2. **Thread Pool**: Implement ExecutorService for efficient thread management
3. **Non-blocking I/O**: Use NIO or netty for high-performance networking
4. **Message Protocol**: Implement a structured protocol for more complex communication
5. **Connection Management**: Add connection pooling and lifecycle management
6. **Enhanced Logging**: Use logging frameworks like Log4j or SLF4J

## Troubleshooting

### Port Already in Use
If you get a "Port already in use" error:
- Find the process using port 8010 and terminate it, or
- Change the PORT value in both Server.java and Client.java

### Connection Refused
If the client cannot connect:
- Ensure the server is running first
- Check that `localhost` resolves to `127.0.0.1`
- Verify port 8010 is accessible

### No Response Received
- Check the server is not stuck on a previous connection
- Ensure the socket timeout isn't being triggered
- Verify the client is sending the message correctly

## Log Files
- `server_errors.log`: Contains server-side errors and stack traces
- `client_errors.log`: Contains client-side errors and stack traces

## Learning Resources
- Java Socket Programming: Official Java Documentation
- TCP/IP Protocols: Networking fundamentals
- I/O Streams: Java I/O mechanisms

## Notes
- This is a basic educational project
- Not suitable for production use
- Designed to teach networking fundamentals
- Demonstrates proper resource cleanup patterns

---

**Happy Learning!** 🚀
