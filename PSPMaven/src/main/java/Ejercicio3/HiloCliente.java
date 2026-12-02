package Ejercicio3;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class HiloCliente implements Runnable {
    Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            while (true) {
                out.println("<======== MENU =======>\n" +
                        "> 1 - Listar\n" +
                        "> 2 - Mostrar info\n" +
                        "> 0 - Salir");
                out.println("0");

                String resp = in.nextLine();

                if (resp.equals("0")) break;

                switch (resp){
                    case "1":
                        break;
                    case "2":
                        break;
                    default:
                        out.println("Opcion: ["+resp+"] no valida");
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
