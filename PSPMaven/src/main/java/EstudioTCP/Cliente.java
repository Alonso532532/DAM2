package EstudioTCP;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream());

            Scanner sc = new Scanner(System.in);

            String resp="";
            while (!resp.equals("0")){
                resp="";
                while (!resp.equals("0")) {
                    resp = in.nextLine();
                    if (!resp.equals("0")) System.out.println(resp);
                }

                System.out.print(">");
                out.println(sc.nextLine());
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
