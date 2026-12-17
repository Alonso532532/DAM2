package BowTCP;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Servidor {
    static void main() {
        try (ServerSocket serverSocket = new ServerSocket(5322)){
            Socket socket = serverSocket.accept();

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());
            outo.flush();
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());

            out.println("Mensaje 1 Server");
            outo.writeObject(new Cosa("Objeto 1 Server"));

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());

            out.println("Mensaje 2 Server");
            outo.writeObject(new Cosa("Objeto 2 Server"));

            System.out.println(in.nextLine());
            System.out.println((Cosa) ino.readObject());

            out.println("Mensaje 3 Server");
            outo.writeObject(new Cosa("Objeto 3 Server"));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
