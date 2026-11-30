package cosa.cosica;

import cosa.cosica.repositorios.ClienteRepositorio;
import cosa.cosica.repositorios.IngredienteRepositorio;
import cosa.cosica.repositorios.PedidoRepositorio;
import cosa.cosica.repositorios.PlatoRepositorio;
import cosa.cosica.servicios.MenuServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CosicaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(CosicaApplication.class, args);
	}

	@Autowired
	MenuServicio menuServicio;

	@Autowired
	ClienteRepositorio clienteRepositorio;

	@Autowired
	PlatoRepositorio platoRepositorio;

	@Autowired
	IngredienteRepositorio ingredienteRepositorio;

	@Autowired
	PedidoRepositorio pedidoRepositorio;

	@Override
	public void run(String... args) throws Exception {
		menuServicio.crearCliente("Albert", 43);
		menuServicio.crearCliente("Pblerix", 23);
		menuServicio.crearCliente("Octoprol", 54);

		menuServicio.crearPlato("Abolondigas");

		menuServicio.pedir(1L, 1L);

		menuServicio.hacerPedido("Erik", 20,"Puntillas");
		menuServicio.pedir(2L, 2L);


		menuServicio.crearIngrediente("calamares");
		menuServicio.crearIngrediente("pan");
		menuServicio.crearIngrediente("carne picada");
		menuServicio.crearIngrediente("salsa");

		menuServicio.crearPlato("Hamburguesa");

		menuServicio.asignarIngrediente(1L, 3L);
		menuServicio.asignarIngrediente(1L, 4L);
		menuServicio.asignarIngrediente(2L, 1L);
		menuServicio.asignarIngrediente(2L, 2L);
		menuServicio.asignarIngrediente(3L, 3L);
		menuServicio.asignarIngrediente(3L, 2L);

		clienteRepositorio.findByEdadBetween(30, 60);
		menuServicio.pedidosPorGenteMayorDe(20);
	}
}
