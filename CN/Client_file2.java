package CN;
import java.net.*;
import java.io.*;
import java.nio.file.*;
public class Client_file2 {
    public static void main(String[] args) throws Exception{
        Socket s=new Socket("localhost",5000);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        BufferedReader br = new BufferedReader(new FileReader("input.txt"));

        String data = "";
        String line;

        while((line = br.readLine())!=null){
            data = data + line + "\n";
        }
        br.close();

        out.writeUTF(data);

        // Receive results
        int vowels = in.readInt();
        int consonants = in.readInt();
        int words = in.readInt();
        int digits = in.readInt();
        int lines = in.readInt();

        // Display results
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
        System.out.println("Number of words: " + words);
        System.out.println("Number of digits: " + digits);
        System.out.println("Number of lines: " + lines);

        s.close();


    }
}
