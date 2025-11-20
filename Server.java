import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final int PORT = 8010;
    private final int TIMEOUT_MILLIS = 10000;
    private ServerSocket socket;
    private static final String LOG_FILE_PATH = "./server_errors.log";
    private static File logFile = null;
    private static PrintWriter printWriter = null;

    public void run() throws Exception {
        
        socket = new ServerSocket(PORT);
        socket.setSoTimeout(TIMEOUT_MILLIS);

        while (true) {
            System.out.println("Server listening on port: "+PORT);
            Socket acceptedConnection = socket.accept();
            System.out.println("Connection accepted from client: " + acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            toClient.println("Hello from server");

            
            toClient.close();
            fromClient.close();
            acceptedConnection.close();
        }
    }

    public static void main(String[] args) {
        Server server = new Server();
        try {
            logFile = new File(LOG_FILE_PATH);
            if (!logFile.exists()) {
                logFile.createNewFile();
            }
            printWriter = new PrintWriter(logFile);

            server.run();
        }
        catch (Exception ex) {
            System.out.println("ERROR: "+ex.getMessage());
            ex.printStackTrace(printWriter);
            printWriter.flush();
        }
        finally {
            
        }

    }
}