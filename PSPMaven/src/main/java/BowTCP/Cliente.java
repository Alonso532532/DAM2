package BowTCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static void main() {
        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());
            outo.flush();
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());

            out.println("Mensaje 1 CLIENTE");
            outo.writeObject(new Cosa("Objeto 1 CLIENTE"));

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());

            out.println("Mensaje 2 CLIENTE");
            outo.writeObject(new Cosa("Objeto 2 CLIENTE"));

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());

            out.println("Mensaje 3 CLIENTE");
            outo.writeObject(new Cosa("Objeto 3 CLIENTE"));

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
