package PostExamne;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.HashMap;
import java.util.Map;

public class Server {
    static DatagramSocket socket;
    static void main(String[] args) {

        Map<String, Integer> contactos = new HashMap<>();

        contactos.put("Pablerix", 122);
        contactos.put("Lozan", 534);

        try {

            socket = new DatagramSocket(5322);

            while (true){

                if (recivirInfo().getTipo().equals(Info.Tipo.CONEXION)){

                    while (true){
                        enviarInfo(new Info("1 - Listar contactos | 2 - Añadir contactos | 3 - Buscar contacto | 0 - Salir", Info.Tipo.FIN_MENSAJE));

                        Info op = recivirInfo();

                        if (op.getMensaje().equals("0")) break;

                        switch (op.getMensaje()){
                            case "1":
                                enviarInfo(new Info(contactos.keySet().toString(), Info.Tipo.MENSAJE));
                                break;
                            case "2":
                                enviarInfo(new Info("Nombre", Info.Tipo.FIN_MENSAJE));
                                String nombre = recivirInfo().getMensaje();
                                if (contactos.get(nombre) != null) {
                                    enviarInfo(new Info("ERROR - Ya existe", Info.Tipo.MENSAJE));
                                    break;
                                }
                                enviarInfo(new Info("Teléfono", Info.Tipo.FIN_MENSAJE));
                                int telefono;
                                try {
                                    telefono = Integer.parseInt(recivirInfo().getMensaje());
                                } catch (Exception e) {
                                    enviarInfo(new Info("ERROR - No es un numero", Info.Tipo.MENSAJE));
                                    break;
                                }

                                contactos.put(nombre, telefono);
                                enviarInfo(new Info("Añadido con éxito", Info.Tipo.MENSAJE));

                                break;
                            case "3":

                                enviarInfo(new Info("Dame el nombre", Info.Tipo.FIN_MENSAJE));

                                nombre = recivirInfo().getMensaje();
                                if (contactos.get(nombre) == null) {
                                    enviarInfo(new Info("ERROR - No existe", Info.Tipo.MENSAJE));
                                    break;
                                }

                                enviarInfo(new Info(nombre+": "+contactos.get(nombre).toString(), Info.Tipo.MENSAJE));

                                break;
                            default:
                                enviarInfo(new Info("opción inválida", Info.Tipo.MENSAJE));
                        }

                    }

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
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321);

        socket.send(packet);
    }
}
