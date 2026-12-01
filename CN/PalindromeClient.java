package CN;
import java.io.*;
import java.util.*;
import java.net.*;
public class PalindromeClient {
    public static void main(String[] args) throws Exception{

        Socket s = new Socket("localhost",5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);
        
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter a word");
        String word = sc.next();

        System.out.println("word : "+word);

        out.println(word);

        String result = in.readLine();
        System.out.println("RESULT : "+result);

        s.close();
    }
}
