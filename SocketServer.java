import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer implements Runnable{

    private int thisServerPort;

    // This constructor forces port to be passed in, and that is necessary for startup of ServerSocket
    public SocketServer(int iPort) {
        thisServerPort = iPort;
    }

    public void run() {

        try(ServerSocket oServerSocket = new ServerSocket(thisServerPort)) {

            System.out.println("Server is listening on port " + thisServerPort);

            while(true) {

                Socket oSocket = oServerSocket.accept(); // waiting/listening for call
                System.out.println("[server]: New client connected: " + oSocket.getRemoteSocketAddress());

                //Handling the input
                InputStream input = oSocket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));

                // Preparing for output
                OutputStream output = oSocket.getOutputStream();
                PrintWriter writer = new PrintWriter(output, true);

                String sReceivedMessage = reader.readLine();
                System.out.println("[server]: Server received message: " + sReceivedMessage);

                // Split the message into an array
                String[] parts = sReceivedMessage.split(",");

                // Convert each to int and sum
                int n1 = Integer.parseInt(parts[0].trim());
                int n2 = Integer.parseInt(parts[1].trim());
                int n3 = Integer.parseInt(parts[2].trim());
                int sum = n1 + n2 + n3;

                // Reply with the sum
                writer.println(sum);
                writer.flush();

                writer.println("Server received message.");
                writer.flush();
            }
        }
        catch (IOException ex) {

            System.out.println("[server]: Server exception: " + ex.getMessage());
            ex.printStackTrace();//prints error lines

        }
    }
}