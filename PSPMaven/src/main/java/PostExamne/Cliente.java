package PostExamne;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    static DatagramSocket socket;
    static void main() {

        Scanner sc = new Scanner(System.in);

        try {

            socket = new DatagramSocket(5321);

            enviarInfo(new Info("", Info.Tipo.CONEXION));

        while (true) {
            while (true) {
                Info info = recivirInfo();

                if (info.getTipo().equals(Info.Tipo.MENSAJE) || info.getTipo().equals(Info.Tipo.FIN_MENSAJE)) System.out.println(info.getMensaje());

                if (!info.getTipo().equals(Info.Tipo.MENSAJE)) break;
            }


            System.out.print("> ");

            String op = sc.nextLine();
            if (!op.equals("0")) {
                enviarInfo(new Info(op, Info.Tipo.MENSAJE));
            } else {
                enviarInfo(new Info("", Info.Tipo.DESCONEXION));
                break;
            }

        }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    static Info recivirInfo() throws Exception {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        ObjectInputStream ino = new ObjectInputStream(in);

        return (Info) ino.readObject();
    }

    static void enviarInfo(Info info) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream outo = new ObjectOutputStream(out);
        outo.writeObject(info);

        byte[] bytes = out.toByteArray();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322);

        socket.send(packet);
    }
}
