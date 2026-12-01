
package CN;
import java.io.*;
import java.net.*;

class ClientHandler extends Thread {

    Socket s;

    ClientHandler(Socket s) {
        this.s = s;
    }

    public void run() {
        try {
            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                s.getOutputStream(), true
            );

            String word = in.readLine();

            String rev = "";

            for(int i = word.length()-1; i >= 0; i--) {
                rev = rev + word.charAt(i);
            }

            if(word.equalsIgnoreCase(rev)) {
                out.println("Palindrome");
            }
            else {
                out.println("Not palindrome");
            }

            s.close();

        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}

public class PS {

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);

        System.out.println("Server waiting...");

        while(true) {

            Socket s = ss.accept();

            System.out.println("Client connected");

            ClientHandler ch = new ClientHandler(s);

            ch.start();
        }
    }
}
