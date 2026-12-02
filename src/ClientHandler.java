import java.net.*;
import java.io.*;

public class ClientHandler implements Runnable{
    Socket s;
    public ClientHandler(Socket s){
        this.s = s;
    }
    public void run(){
        try{
            System.out.println("Client Connected");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String line = "";

            PrintWriter pw = new PrintWriter(s.getOutputStream(),true);


            while((line = in.readLine()) != null){
                System.out.println("Server: " + line);
                pw.println("Echo: " + line);
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }finally{
            try{
                s.close();
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }
    }
}