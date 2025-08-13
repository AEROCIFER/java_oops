import java.net.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class server {
    public static void main(String[] args) {
        // The server's port number
        int port = 12345;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("DayTime Server started at port " + port);

            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("Client connected from " + clientSocket.getInetAddress());

                    // Get current date and time
                    String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

                    // Send the current time to the client
                    PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                    out.println(currentTime);

                    System.out.println("Sent current time: " + currentTime);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

