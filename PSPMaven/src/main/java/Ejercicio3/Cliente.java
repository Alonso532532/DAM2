package Ejercicio3;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            while (true){

                String resp = "";
                while (!resp.equals("0")){

                    resp = in.nextLine();

                    if (!resp.equals("0")) System.out.println(resp);

                }

                System.out.print("> ");

                String op = sc.nextLine();
                out.println(op);

                if (op.equals("0")) break;

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
