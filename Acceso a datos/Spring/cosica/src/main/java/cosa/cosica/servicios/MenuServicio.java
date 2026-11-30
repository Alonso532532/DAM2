package cosa.cosica.servicios;

import cosa.cosica.modelos.Cliente;
import cosa.cosica.modelos.Ingrediente;
import cosa.cosica.modelos.Pedido;
import cosa.cosica.modelos.Plato;
import cosa.cosica.repositorios.ClienteRepositorio;
import cosa.cosica.repositorios.IngredienteRepositorio;
import cosa.cosica.repositorios.PedidoRepositorio;
import cosa.cosica.repositorios.PlatoRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class MenuServicio {
    @Autowired
    ClienteRepositorio clienteRepositorio;

    @Autowired
    PlatoRepositorio platoRepositorio;

    @Autowired
    IngredienteRepositorio ingredienteRepositorio;

    @Autowired
    PedidoRepositorio pedidoRepositorio;

    public void crearCliente(String nombre, int edad){
        clienteRepositorio.save(Cliente.builder().nombre(nombre).edad(edad).build());
    }

    public void crearPlato(String nombre){
        platoRepositorio.save(Plato.builder().nombre(nombre).build());
    }


    public void pedir(Long clienteId, Long platoId){
        Plato plato = platoRepositorio.findById(platoId).orElseThrow(()->new IllegalArgumentException("El id: "+platoId+" de plato no existe"));
        Cliente cliente = clienteRepositorio.findById(clienteId).orElseThrow(()->new IllegalArgumentException("El id: "+clienteId+" de cliente no existe"));

        Pedido pedido = Pedido.builder().cliente(cliente).platoPedido(plato).build();

        pedidoRepositorio.save(pedido);
    }

    public void hacerPedido(String nombreCliente, int edadCliente, String nombrePlato){
        Plato plato = Plato.builder().nombre(nombrePlato).build();
        Cliente cliente = Cliente.builder().nombre(nombreCliente).edad(edadCliente).build();

        platoRepositorio.save(plato);
        clienteRepositorio.save(cliente);

        Pedido pedido = Pedido.builder().cliente(cliente).platoPedido(plato).build();

        pedidoRepositorio.save(pedido);
    }

    public void eliminarCliente(Long id){
        clienteRepositorio.delete(clienteRepositorio.findById(id).get());
    }

    @Transactional
    public void daticosPrueba(){
        platoRepositorio.findAll().forEach(p-> System.out.println(p.getPedidos()));
    }

    public void crearIngrediente(String nombre){
        ingredienteRepositorio.save(Ingrediente.builder().nombre(nombre).build());
    }

    @Transactional
    public void asignarIngrediente(Long idPlato, Long idIngrediente){
        platoRepositorio.findById(idPlato).get().getIngredientes().add(ingredienteRepositorio.findById(idIngrediente).get());
    }

    @Transactional
    public void pedidosPorGenteMayorDe(int edad){
        pedidoRepositorio.findByClienteEdadGreaterThan(edad).forEach(System.out::println);
    }
}
