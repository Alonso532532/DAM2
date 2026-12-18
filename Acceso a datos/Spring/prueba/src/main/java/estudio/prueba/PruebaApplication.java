package estudio.prueba;

import estudio.prueba.modelos.Atraccion;
import estudio.prueba.modelos.Cliente;
import estudio.prueba.modelos.InformeAtraccion;
import estudio.prueba.modelos.Trabajador;
import estudio.prueba.repositorios.AtraccionRepositorio;
import estudio.prueba.repositorios.ClienteRepositorio;
import estudio.prueba.repositorios.TrabajadorRepositorio;
import estudio.prueba.servicios.ParqueServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class PruebaApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(PruebaApplication.class, args);
	}

	@Autowired
	AtraccionRepositorio atraccionRepositorio;

	@Autowired
	ClienteRepositorio clienteRepositorio;

	@Autowired
	TrabajadorRepositorio trabajadorRepositorio;

	@Autowired
	ParqueServicio parqueServicio;

	private final Scanner sc = new Scanner(System.in);

	@Override
	public void run(String... args) throws Exception {
		int opcion;
		do {
			mostrarMenu();
			opcion = leerInt("Opción: ");
			try {
				ejecutar(opcion);
			} catch (UnsupportedOperationException e) {
				System.out.println("⚠ Método del servicio sin implementar: " + e.getMessage());
			} catch (Exception e) {
				System.out.println("✖ Error: " + e.getMessage());
			}
		} while (opcion != 0);
		System.out.println("¡Hasta luego!");
	}

	// ---------------------------------------------------------------------
	// MENÚ
	// ---------------------------------------------------------------------

	private void mostrarMenu() {
		System.out.println("""

                ========== PARQUE DE ATRACCIONES ==========
                --- CREAR ---
                 1. Crear atracción
                 2. Crear cliente
                 3. Crear trabajador
                --- LISTAR ---
                 4. Listar atracciones
                 5. Listar clientes
                 6. Listar trabajadores
                --- MODIFICAR ---
                 7. Modificar atracción
                 8. Modificar cliente
                --- BORRAR ---
                 9. Borrar atracción
                10. Borrar cliente
                11. Borrar trabajador
                --- RELACIONAR ---
                12. Asignar encargado a una atracción
                13. Añadir trabajador a una atracción
                14. Registrar visita de un cliente
                --- ROMPER RELACIONES ---
                15. Quitar encargado de una atracción
                16. Quitar trabajador de una atracción
                17. Quitar visita de un cliente
                --- CONSULTAS ---
                18. Atracciones con precio máximo
                19. Clientes de una atracción
                20. Informe general de atracciones
                 0. Salir
                ===========================================""");
	}

	private void ejecutar(int opcion) {
		switch (opcion) {
			case 1 -> {
				Atraccion a = parqueServicio.crearAtraccion(
						leerTexto("Nombre: "),
						leerInt("Intensidad: "),
						leerDouble("Precio: "));
				System.out.println("✔ Atracción creada con id " + a.getId());
			}
			case 2 -> {
				Cliente c = parqueServicio.crearCliente(
						leerTexto("Nombre: "),
						leerTexto("DNI: "),
						leerTexto("Edad: "));
				System.out.println("✔ Cliente creado con id " + c.getId());
			}
			case 3 -> {
				Trabajador t = parqueServicio.crearTrabajador(
						leerTexto("Nombre: "),
						leerTexto("DNI: "),
						leerTexto("Edad: "));
				System.out.println("✔ Trabajador creado con id " + t.getId());
			}
			case 4 -> imprimirAtracciones(parqueServicio.listarAtracciones());
			case 5 -> imprimirClientes(parqueServicio.listarClientes());
			case 6 -> imprimirTrabajadores(parqueServicio.listarTrabajadores());
			case 7 -> {
				Long id = leerLong("Id de la atracción: ");
				System.out.println("(Deja vacío lo que no quieras cambiar)");
				parqueServicio.modificarAtraccion(id,
						leerTextoOpcional("Nuevo nombre: "),
						leerIntOpcional("Nueva intensidad: "),
						leerDoubleOpcional("Nuevo precio: "));
				System.out.println("✔ Atracción modificada");

			}
			case 8 -> {
				Long id = leerLong("Id del cliente: ");
				System.out.println("(Deja vacío lo que no quieras cambiar)");
				parqueServicio.modificarCliente(id,
						leerTextoOpcional("Nuevo nombre: "),
						leerTextoOpcional("Nueva edad: "));
				System.out.println("✔ Cliente modificado");
			}
			case 9 -> {
				parqueServicio.borrarAtraccion(leerLong("Id de la atracción: "));
				System.out.println("✔ Atracción borrada");
			}
			case 10 -> {
				parqueServicio.borrarCliente(leerLong("Id del cliente: "));
				System.out.println("✔ Cliente borrado");
			}
			case 11 -> {
				parqueServicio.borrarTrabajador(leerLong("Id del trabajador: "));
				System.out.println("✔ Trabajador borrado");
			}
			case 12 -> {
				parqueServicio.asignarEncargado(
						leerLong("Id de la atracción: "),
						leerLong("Id del trabajador encargado: "));
				System.out.println("✔ Encargado asignado");
			}
			case 13 -> {
				parqueServicio.anadirTrabajadorAAtraccion(
						leerLong("Id del trabajador: "),
						leerLong("Id de la atracción: "));
				System.out.println("✔ Trabajador añadido a la atracción");
			}
			case 14 -> {
				parqueServicio.registrarVisita(
						leerLong("Id del cliente: "),
						leerLong("Id de la atracción: "));
				System.out.println("✔ Visita registrada");
			}
			case 15 -> {
				parqueServicio.quitarEncargado(leerLong("Id de la atracción: "));
				System.out.println("✔ Encargado eliminado");
			}
			case 16 -> {
				parqueServicio.quitarTrabajadorDeAtraccion(
						leerLong("Id del trabajador: "),
						leerLong("Id de la atracción: "));
				System.out.println("✔ Trabajador quitado de la atracción");
			}
			case 17 -> {
				parqueServicio.quitarVisita(
						leerLong("Id del cliente: "),
						leerLong("Id de la atracción: "));
				System.out.println("✔ Visita eliminada");
			}
			case 18 -> imprimirAtracciones(
					parqueServicio.buscarAtraccionesPorPrecioMaximo(leerDouble("Precio máximo: ")));
			case 19 -> imprimirClientes(
					parqueServicio.buscarClientesDeAtraccion(leerLong("Id de la atracción: ")));
			case 20 -> imprimirInforme(parqueServicio.generarInformeAtracciones());
			case 0 -> { }
			default -> System.out.println("Opción no válida");
		}
	}

	// ---------------------------------------------------------------------
	// IMPRESIÓN (solo campos simples, nunca recorre relaciones)
	// ---------------------------------------------------------------------

	private void imprimirAtracciones(List<Atraccion> lista) {
		if (lista.isEmpty()) {
			System.out.println("(sin resultados)");
			return;
		}
		lista.forEach(a -> System.out.printf("[%d] %s | intensidad %d | %.2f €%n",
				a.getId(), a.getNombre(), a.getIntensidad(), a.getPrecio()));
	}

	private void imprimirClientes(List<Cliente> lista) {
		if (lista.isEmpty()) {
			System.out.println("(sin resultados)");
			return;
		}
		lista.forEach(c -> System.out.printf("[%d] %s | DNI %s | edad %s%n",
				c.getId(), c.getNombre(), c.getDni(), c.getEdad()));
	}

	private void imprimirTrabajadores(List<Trabajador> lista) {
		if (lista.isEmpty()) {
			System.out.println("(sin resultados)");
			return;
		}
		lista.forEach(t -> System.out.printf("[%d] %s | DNI %s | edad %s%n",
				t.getId(), t.getNombre(), t.getDni(), t.getEdad()));
	}

	private void imprimirInforme(List<InformeAtraccion> informe) {
		if (informe.isEmpty()) {
			System.out.println("(sin resultados)");
			return;
		}
		for (InformeAtraccion i : informe) {
			System.out.printf("%s | encargado: %s | visitantes: %d | trabajadores: %s%n",
					i.nombre(),
					i.nombreEncargado() != null ? i.nombreEncargado() : "—",
					i.numVisitantes(),
					i.nombresTrabajadores());
		}
	}

	// ---------------------------------------------------------------------
	// LECTURA DE DATOS
	// ---------------------------------------------------------------------

	private String leerTexto(String mensaje) {
		System.out.print(mensaje);
		return sc.nextLine().trim();
	}

	/** Devuelve null si el usuario deja la línea vacía. */
	private String leerTextoOpcional(String mensaje) {
		String s = leerTexto(mensaje);
		return s.isEmpty() ? null : s;
	}

	private int leerInt(String mensaje) {
		while (true) {
			try {
				return Integer.parseInt(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número entero válido.");
			}
		}
	}

	private Integer leerIntOpcional(String mensaje) {
		while (true) {
			String s = leerTexto(mensaje);
			if (s.isEmpty()) return null;
			try {
				return Integer.parseInt(s);
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número entero válido o deja vacío.");
			}
		}
	}

	private Long leerLong(String mensaje) {
		while (true) {
			try {
				return Long.parseLong(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Introduce un id válido.");
			}
		}
	}

	private Double leerDouble(String mensaje) {
		while (true) {
			try {
				return Double.parseDouble(leerTexto(mensaje).replace(',', '.'));
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número válido.");
			}
		}
	}

	private Double leerDoubleOpcional(String mensaje) {
		while (true) {
			String s = leerTexto(mensaje);
			if (s.isEmpty()) return null;
			try {
				return Double.parseDouble(s.replace(',', '.'));
			} catch (NumberFormatException e) {
				System.out.println("Introduce un número válido o deja vacío.");
			}
		}
	}
}
