import java.io.*;
import java.net.*;

public class client {
    public static void main(String args[]) throws IOException {

        Socket objclient = new Socket("localhost", 9005);

        DataOutputStream dout = new DataOutputStream(objclient.getOutputStream());
        dout.writeUTF("\nHi Server... Today's date ??" + "\n");
        DataInputStream din = new DataInputStream(objclient.getInputStream());
        String msg2 = din.readUTF();
        System.out.println("Client Received message From Server.." + msg2.toUpperCase());
    }
}

