package EstudioTCP;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class HiloCliente implements Runnable{

    Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream());

            String op = "";
            while (!op.equals("0")){
                out.println(
                        "<==== MENU ====>\n"+
                                "> 1 - Sumar\n"+
                                "> 2 - Restar\n"+
                                "> 0 - Salir"
                );
                out.println("0");

                op = in.nextLine();

                out.println(op);

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
