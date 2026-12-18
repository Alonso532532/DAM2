package BowUDP;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.file.Files;

public class Servidor {

    static DatagramSocket socket;

    static void main() {
        try {
            socket = new DatagramSocket(5322);

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

            enviarTexto("Texto Servidor 1");
            enviarCosa(new Cosa("Objeto Servidor 1"));

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

            enviarTexto("Texto Servidor 2");
            enviarCosa(new Cosa("Objeto Servidor 2"));

            System.out.println(recivirTexto());
            System.out.println(recivirCosa());

            enviarTexto("Texto Servidor 3");
            enviarCosa(new Cosa("Objeto Servidor 3"));


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static String recivirTexto() throws IOException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        return new String(packet.getData()).trim();
    }

    static Cosa recivirCosa() throws IOException, ClassNotFoundException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        ObjectInputStream ino = new ObjectInputStream(in);

        return (Cosa) ino.readObject();
    }

    static void enviarTexto(String texto) throws IOException {
        byte[] bytes = texto.getBytes();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321);

        socket.send(packet);
    }

    static void enviarCosa(Cosa cosa) throws IOException, ClassNotFoundException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream outo = new ObjectOutputStream(out);
        outo.writeObject(cosa);

        byte[] bytes = out.toByteArray();
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321);

        socket.send(packet);
    }
}