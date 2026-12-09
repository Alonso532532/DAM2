package mongo.demoSpringMongo;

import lombok.RequiredArgsConstructor;
import mongo.demoSpringMongo.modelos.Producto;
import mongo.demoSpringMongo.repositorio.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
@RequiredArgsConstructor
public class DemoSpringMongoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringMongoApplication.class, args);
	}

	private final ProductoRepository productoRepository;

	@Override
	public void run(String... args) throws Exception {
		System.out.println("<===== Limpieza =====>");
		productoRepository.deleteAll();

		System.out.println("<===== Crud basico =====>");
		Producto p1 = Producto.builder().sku("IKE-001").nombre("Iker").categoria("Lozanos").precio(67D).stock(20).etiquetas(List.of("Romero", "Romerez")).build();
		Producto p2 = Producto.builder().sku("CAR-002").nombre("Carnet de luis java").categoria("Sufrida").precio(0.01D).stock(30).etiquetas(List.of("Del paleolitico", "No sirve")).build();
		Producto p3 = Producto.builder().sku("PAN-003").nombre("Pantalla OLED").categoria("Lozanos").precio(500D).stock(2).etiquetas(List.of("Carico", "Romero")).build();

		System.out.println("<===== Guardo estos productos =====>");
		List<Producto> listaProductos = List.of(p1, p2, p3);
		listaProductos.forEach(System.out::println);

		productoRepository.saveAll(listaProductos);

		System.out.println("<===== Cantidad de productos =====>");
		System.out.println("> "+productoRepository.findAll().size());
		System.out.println("<===== Muestro los productos =====>");
		productoRepository.findAll().forEach(System.out::println);

		// Compruebo el Dirty Checking


		// Lo traigo de la BBDD

		p1.setPrecio(1000D);

		Optional<Producto> productoMod = productoRepository.findById(p1.getId());

		if (productoMod.isPresent()){
			Producto productoModificar = productoMod.get();
			System.out.println("No se guarda el cambio"+productoModificar);
			System.out.println("Lo guardo para que se actualizen los cambios");
			productoRepository.save(p1);
			System.out.println("Confirmo el cambio");
			Producto productoTrasUpdate = productoRepository.findById("6b1999bfe2467466cfade979").orElseThrow(() -> new IllegalArgumentException("GITANO!"));
			System.out.println(productoTrasUpdate);
		}



		//System.out.println("<=====  =====>");


		// Crear y guardar
//		Producto producto = Producto.builder().sku("BY31232313CA").nombre("Cosa").categoria("Cosas").precio(15.2).stock(12).build();
//		productoRepository.save(producto);

		// Seleccionar todo
//		List<Producto> productoList = productoRepository.findAll();
//		System.out.println(productoList);

		// Delete
//		Producto producto = productoRepository.findById("6b0727202f292d7e130c4503").orElseThrow(()->new IllegalArgumentException("Iker"));
//		System.out.println(producto);
//		productoRepository.delete(producto);
	}
}
