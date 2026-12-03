package CN;

import java.net.*;
import java.io.*;

public class Server_file {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Waiting for client...");

        Socket s = ss.accept();

        System.out.println("Client connected!");

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        // Receive file size
        long size = in.readLong();

        // Create output file
        FileOutputStream fout =
            new FileOutputStream("received.txt");

        // Receive file contents
        byte buffer[] = new byte[4096];

        int bytesRead;

        while (size > 0 &&
              (bytesRead = in.read(buffer, 0,
                  (int)Math.min(buffer.length, size))) != -1) {

            fout.write(buffer, 0, bytesRead);

            size -= bytesRead;
        }

        fout.close();

        System.out.println("File received successfully!");

        s.close();
        ss.close();
    }
}