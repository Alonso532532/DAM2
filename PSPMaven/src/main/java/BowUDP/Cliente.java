package BowUDP;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class Cliente {

    static DatagramSocket socket;

    static void main() {
        try {
            socket = new DatagramSocket(5321);

            enviarTexto("Texto Cliente 1");
            enviarCosa(new Cosa("Objeto cliente 1"));

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

            enviarTexto("Texto Cliente 2");
            enviarCosa(new Cosa("Objeto cliente 2"));

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

            enviarTexto("Texto Cliente 3");
            enviarCosa(new Cosa("Objeto cliente 3"));

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void enviarTexto(String texto) throws IOException {
        byte[] bytes = texto.getBytes();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322);

        socket.send(packet);
    }

    static String recivirTexto() throws IOException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        return new String(packet.getData()).trim();
    }

    static Cosa recivirCosa() throws Exception {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        ObjectInputStream ino = new ObjectInputStream(in);

        return (Cosa) ino.readObject();
    }

    static void enviarCosa(Cosa cosa) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream outo = new ObjectOutputStream(out);
        outo.writeObject(cosa);

        byte[] bytes = out.toByteArray();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322);

        socket.send(packet);
    }
}
