package CN;

import java.net.*;
import java.io.*;

public class Client_file {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        File file = new File("input.txt");

        FileInputStream fin = new FileInputStream(file);

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        // Send file size
        out.writeLong(file.length());

        // Send file contents
        byte buffer[] = new byte[4096];
        int bytesRead;

        while ((bytesRead = fin.read(buffer)) != -1) {
            out.write(buffer, 0, bytesRead);
        }

        out.flush();

        System.out.println("File sent successfully!");

        fin.close();
        s.close();
    }
}