package CN;

import java.net.*;
import java.io.*;
import java.util.*;

public class CalculatorClient {
    public static void main (String args[]){
        try{
            Socket s=new Socket("localhost",5000);

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(),true);

            Scanner sc = new Scanner (System.in);

            while(true){
                System.out.println("Enter expression (eg: 12 + 5)");
                System.out.println("Type exit to stop:");

                String request = sc.nextLine();
                out.println(request);

                if(request.equalsIgnoreCase("exit"))
                    break;
                String result = in.readLine();
                System.out.println(result);
            }
            s.close();
            sc.close();

        }catch(Exception e){
            System.out.println(e);
        }
    }
}
