package CN;

import java.io.*;
import java.net.*;
import java.util.*;

public class Client_file {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost",5000);

        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        Scanner sc = new Scanner (System.in);

        System.out.println("Enter the number of integers:");
        int n = sc.nextInt();

        out.writeInt(n);

        System.out.println("Enter the integers:");

        for(int i = 0 ; i<n ; i++){
            int num = sc.nextInt();
            out.writeInt(num);
        }

        System.out.println("Numbers successfully sent to server");

        s.close();
        sc.close();
    }  
}
