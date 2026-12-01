package CN;
import java.io.*;
import java.util.*;
import java.net.*;
public class PalindromeServer {
    public static void main(String[] args) throws Exception{
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting...");

        Socket s = ss.accept();
        System.out.println("Client connected");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);

        String word = in.readLine();

        String rev ="";

        for(int i = word.length()-1;i>=0;i--){
            rev = rev + word.charAt(i);
        }
        String trimmedW = word.trim();
        String trimmedR = rev.trim();

        if(trimmedR.equalsIgnoreCase(trimmedW)){
            out.println("Palindrome");
        }
        else{
            out.println("NOt palindrome");
        }
        s.close();
        ss.close();

    }
}
