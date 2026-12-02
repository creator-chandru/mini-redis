import java.net.*;
import java.io.*;
class EchoServer{
    public static void main (String args[]){
        try{
            ServerSocket serv = new ServerSocket(9000);
            System.out.println("Server is listening on port 9000");

            Socket s = serv.accept();
            System.out.println("Client Connected");

            BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String line = "";

            PrintWriter pw = new PrintWriter(s.getOutputStream(),true);


            while((line = in.readLine()) != null){
                System.out.println("Server: " + line);
                pw.println("Echo: " + line);
            }

            s.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}