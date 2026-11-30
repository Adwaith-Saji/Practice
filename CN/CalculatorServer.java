package CN;

import java.net.*;
import java.io.*;

public class CalculatorServer {
    public static void main(String args[]){

        try{
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server waithing for client...");

            while(true){
                Socket s = ss.accept();
                System.out.println("client connected");

                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
                PrintWriter out = new PrintWriter(s.getOutputStream(),true);

                String req;

                while((req=in.readLine())!=null){
                    if(req.equalsIgnoreCase("exit"))
                        break;

                    String result;

                    try{
                        String parts[] = req.split(" ");

                        double a = Double.parseDouble(parts[0]);
                        char op = parts[1].charAt(0);
                        double b = Double.parseDouble(parts[2]);

                        double ans=0;

                        switch (op) {
                            case '+':
                                ans=a+b;
                                break;
                            case '-':
                                ans=a-b;
                                break;
                            case '*':
                                ans=a*b;
                                break;
                            case '/':
                                if(b==0)
                                    throw new ArithmeticException();
                                ans=a/b;
                                break;
                        
                            default:
                                result="Eroor : invalid operator";
                                out.println(result);
                                continue;
                        }

                        result="Result = "+ans;
                    }
                    catch(ArithmeticException e){
                        result="ERROR : DIVISION BY ZERO";
                    }
                    catch(Exception e){
                        result="Errror : INVALID INPUT";
                    }

                    out.println(result);
                }
                s.close();
                System.out.println("Client Disconnected");

            }
        
        }
        catch (Exception e){
            System.out.println(e);
        }
    }

}
