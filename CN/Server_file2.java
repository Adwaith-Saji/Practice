package CN;
import java.net.*;
import java.io.*;

public class Server_file2 {
    public static void main(String[] args) throws Exception{

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Waiting for client...");

        Socket s= ss.accept();
        System.out.println("Clieint connected");

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        String data = in.readUTF();

        int vowels=0,consonants=0;
        int digits=0,words=0,lines=0;

        //count vowels,cons,digits
        for(int i=0;i<data.length();i++){
            char ch=data.charAt(i);
            if(ch>='a'&&ch<='z'){
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                    vowels += 1;
                }
                else{
                    consonants++;
                }
            }
            else if(ch >='0' && ch<='9'){
                digits++;
            }
        }
        //count words
        String trimmed = data.trim();

        words = trimmed.split("\\s+").length;

        //count lines
        BufferedReader br = new BufferedReader(new StringReader(data));

        while(br.readLine() != null){
            lines++;
        }

        // Send results to client
        out.writeInt(vowels);
        out.writeInt(consonants);
        out.writeInt(words);
        out.writeInt(digits);
        out.writeInt(lines);
        System.out.println("Results sent to client");

        s.close();
        ss.close();
    }
}
