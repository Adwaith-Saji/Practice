package CN;
import java.net.*;
import java.io.*;
import java.util.*;

public class QuizClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);

        Scanner sc = new Scanner(System.in);

        String question = in.readLine();
        System.out.println("Question: " + question);
    
        System.out.print("Enter your answer: ");
        int answer = sc.nextInt();
    
        out.println(answer);
        // Receive result
        String result = in.readLine();
        System.out.println("Result: " + result);
        s.close();

    }
}