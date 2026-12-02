import java.net.*;
import java.io.*;
class EchoServer{
    public static void main (String args[]){
        try{
            ServerSocket serv = new ServerSocket(9000);
            System.out.println("Server is listening on port 9000");

            while(true){
                Socket s = serv.accept();
                ClientHandler client = new ClientHandler(s);
                Thread t = new Thread(client);
                t.start();
            }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}