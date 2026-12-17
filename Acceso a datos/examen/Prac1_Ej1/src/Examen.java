import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Examen {
    public static void main(String[] args) {
        List<String> lineas;

        try {
            lineas = Files.readAllLines(Path.of("pedidos.csv"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        List<Pedido> pedidos = new ArrayList<>();

        lineas.removeFirst();

        for (String linea : lineas) {
            List<String> elementos = List.of(linea.split(";"));

            if (elementos.get(0).matches("^PED-\\d{3}$")){
                pedidos.add(new Pedido(elementos.get(0), elementos.get(1), elementos.get(2), Double.parseDouble(elementos.get(3)), elementos.get(4), List.of(elementos.get(5).split("[|]"))));
            }
        }

        pedidos.forEach(System.out::println);
        imprimir("Cant pedidos por cat");
        System.out.println(pedidos.stream().collect(Collectors.groupingBy(Pedido::getCategoria, Collectors.counting())));
        imprimir("Pedido más barato");
        System.out.println(pedidos.stream().sorted(Comparator.comparing(Pedido::getPrecio, Comparator.reverseOrder())).limit(1).toList().getFirst());
        imprimir("Pedidos con almenos una funda");
        System.out.println(pedidos.stream().filter(p->p.getProductos().stream().anyMatch(e->e.contains("Funda"))).toList());
        imprimir("Promedio de precios de los pedidos entregados");
        System.out.println(pedidos.stream().filter(p->p.getEstado().equals("ENTREGADO")).collect(Collectors.averagingDouble(Pedido::getPrecio)));



        List<String> pendientes = pedidos.stream().filter(p->p.getEstado().equals("PENDIENTE")).map(p->p.getCodigo().concat(" - ").concat(p.getCliente()).concat(" - ").concat(String.valueOf(p.getPrecio()+"\n"))).toList();

        StringBuilder resultados = new StringBuilder();

        pendientes.forEach(resultados::append);

        try {
            Files.write(Path.of("datos/pendientes/avisos.txt"), resultados.toString().getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void imprimir(String texto){
        System.out.println("\n <====== "+texto+" ======>");
    }

}
