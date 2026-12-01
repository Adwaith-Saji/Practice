package CN;

import java.net.*;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

class ClientHandler extends Thread {

    Socket s;

    ClientHandler(Socket s){
        this.s=s;
    }
    public void run(){
        try{
            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(),true);

            out.println("24+65");

            int ans=Integer.parseInt(in.readLine());

            if (ans == 89){
                out.println("correct ANSWER"); 
            }
            else{
                out.println("Incorrect answer");
            }
            s.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }
}








public class quizServer {
    public static void main(String[] args) throws Exception{

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Quiz Server strated..");
        
        while (true){
            Socket s = ss.accept();
            System.out.println("Client connectectd");

            ClientHandler ch = new ClientHandler(s);
            ch.start();
        }
    
    }    
}
