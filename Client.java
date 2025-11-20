import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
	private final int PORT = 8010;
    private final String HOST = "localhost";
    private InetAddress address;
    private Socket socket = null;
    private PrintWriter toServer = null;
    private static PrintWriter logWriter = null;
    private BufferedReader fromServer = null;
    private static File logFile = null;
    private static final String LOG_FILE_PATH = "./client_errors.log";
    
    public void run() throws UnknownHostException, IOException {
        address = InetAddress.getByName(HOST);
        socket = new Socket(address, PORT);
        toServer = new PrintWriter(socket.getOutputStream());
        fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        toServer.write("Hello from client");
        String line = fromServer.readLine();
        System.out.println("Response from server:\n"+line);

        toServer.close();
        fromServer.close();
        socket.close();
    }

    public static void main(String[] args) {
        Client client = new Client();
        logFile = new File(LOG_FILE_PATH);

        try {
            if (!logFile.exists()) {
                logFile.createNewFile();
            }
            logWriter = new PrintWriter(logFile);
            client.run();
        }
        catch (Exception e) {
            System.out.println("ERROR: "+e.getMessage());
            e.printStackTrace(logWriter);
            logWriter.flush();
        }
        finally {
        }
    }
}
