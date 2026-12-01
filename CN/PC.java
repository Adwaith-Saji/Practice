
package CN;
import java.io.*;
import java.net.*;
import java.util.*;

public class PC {

    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream())
        );

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true
        );

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a word");
        String word = sc.nextLine();

        out.println(word);

        String result = in.readLine();

        System.out.println("RESULT : " + result);

        s.close();
    }
}
