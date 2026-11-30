package CN;

import java.io.*;
import java.net.*;

public class Server_file {
    public static void main(String[] args) throws Exception{

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting for client...");
        
        Socket s= ss.accept();
        System.out.println("Client connected!");

        DataInputStream in = new DataInputStream(s.getInputStream());

        int n = in.readInt();

        PrintWriter odd = new PrintWriter("odd.txt");
        PrintWriter even = new PrintWriter("even.txt");

        System.out.println("Received numbers:");

        for(int i =0;i<n;i++){
            int num = in.readInt();
            System.out.println("\nNumebr :"+num);
            
            if(num%2==0){
                System.out.println(num+ " is Even");
                even.println(num);
            }
            else{
                System.out.println(num + " is ODD");
                odd.println(num);

                boolean prime=true;

                if(num<=1){
                    prime=false;
                }
                else{
                    for(int j=2;j<=n;j++){
                        if(num%j == 0){
                            prime= false;
                            break;
                        }
                    }
                }

                if(prime)
                    System.out.println(num+" is pRIME");
                else
                    System.out.println(num+ " is not Prime");
            }
        
        }
        odd.close();
        even.close();
        System.out.println("\nNumbers saved successfully!");
        s.close();
        ss.close();
    }
}
