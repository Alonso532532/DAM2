package estudio.prueba.servicios;

import estudio.prueba.modelos.Atraccion;
import estudio.prueba.modelos.Cliente;
import estudio.prueba.modelos.InformeAtraccion;
import estudio.prueba.modelos.Trabajador;
import estudio.prueba.repositorios.AtraccionRepositorio;
import estudio.prueba.repositorios.ClienteRepositorio;
import estudio.prueba.repositorios.TrabajadorRepositorio;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ParqueServicio {

    @Autowired
    AtraccionRepositorio atraccionRepositorio;

    @Autowired
    TrabajadorRepositorio trabajadorRepositorio;

    @Autowired
    ClienteRepositorio clienteRepositorio;


    // =====================================================================
    // CREAR
    // =====================================================================

    public Atraccion crearAtraccion(String nombre, Integer intensidad, Double precio) {
        Atraccion a = Atraccion.builder().nombre(nombre).intensidad(intensidad).precio(precio).build();
        atraccionRepositorio.save(a);
        return a;
    }

    public Cliente crearCliente(String nombre, String dni, String edad) {
        Cliente c = Cliente.builder().nombre(nombre).dni(dni).edad(edad).build();
        clienteRepositorio.save(c);
        return c;
    }

    public Trabajador crearTrabajador(String nombre, String dni, String edad) {
        Trabajador t = Trabajador.builder().nombre(nombre).dni(dni).edad(edad).build();
        trabajadorRepositorio.save(t);
        return t;
    }

    // =====================================================================
    // LISTAR (simples, sin tocar relaciones)
    // =====================================================================

    public List<Atraccion> listarAtracciones() {
        return atraccionRepositorio.findAll();
    }

    public List<Cliente> listarClientes() {
        return clienteRepositorio.findAll();
    }

    public List<Trabajador> listarTrabajadores() {
        return trabajadorRepositorio.findAll();
    }

    // =====================================================================
    // MODIFICAR  (un parámetro null significa "no cambiar ese campo")
    // =====================================================================

    public Atraccion modificarAtraccion(Long id, String nombre, Integer intensidad, Double precio) {
        Atraccion atraccion = atraccionRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        if (nombre!=null){
            atraccion.setNombre(nombre);
        }
        if (intensidad!=null){
            atraccion.setIntensidad(intensidad);
        }
        if (precio!=null){
            atraccion.setPrecio(precio);
        }
        atraccionRepositorio.save(atraccion);
        return atraccion;
    }

    public Cliente modificarCliente(Long id, String nombre, String edad) {
        Cliente cliente = clienteRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        if (nombre!=null){
            cliente.setNombre(nombre);
        }
        if (edad!=null){
            cliente.setEdad(edad);
        }
        clienteRepositorio.save(cliente);
        return cliente;
    }

    // =====================================================================
    // BORRAR
    // Pista: ¿qué pasa con las filas de las tablas intermedias y con las
    // atracciones que apuntan a un trabajador si lo borras sin más?
    // =====================================================================

    @Transactional
    public void borrarAtraccion(Long id) {
        Atraccion atraccion = atraccionRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        for (Trabajador trabajador : atraccion.getTrabajadoresTrabajo()) {
            trabajador.getAtraccionesTrabajo().remove(atraccion);
        }
        atraccionRepositorio.delete(atraccion);
    }

    @Transactional
    public void borrarCliente(Long id) {
        Cliente cliente = clienteRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        for (Atraccion atraccion : cliente.getVisita()) {
            atraccion.getVisitantes().remove(cliente);
        }
        clienteRepositorio.delete(cliente);
    }

    @Transactional
    public void borrarTrabajador(Long id) {
        Trabajador trabajador = trabajadorRepositorio.findById(id).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        for (Atraccion atraccionesACargo : trabajador.getAtraccionesACargo()) {
            atraccionesACargo.setTrabajadorACargo(null);
        }
        trabajadorRepositorio.delete(trabajador);
    }

    // =====================================================================
    // RELACIONAR
    // =====================================================================

    /** Atraccion.trabajadorACargo (ManyToOne): deja al trabajador como encargado de la atracción. */
    public void asignarEncargado(Long atraccionId, Long trabajadorId) {
        Atraccion atraccion = atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe"));

        atraccion.setTrabajadorACargo(trabajadorRepositorio.findById(trabajadorId).orElseThrow(()->new IllegalArgumentException("El id no existe")));
        atraccionRepositorio.save(atraccion);
    }

    /** Trabajador.atraccionesTrabajo <-> Atraccion.trabajadoresTrabajo (ManyToMany). */
    @Transactional
    public void anadirTrabajadorAAtraccion(Long trabajadorId, Long atraccionId) {
        Trabajador trabajador = trabajadorRepositorio.findById(trabajadorId).orElseThrow(()->new IllegalArgumentException("El id no existe"));

        trabajador.getAtraccionesTrabajo().add(atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe")));
        trabajadorRepositorio.save(trabajador);
    }

    /** Atraccion.visitantes <-> Cliente.visita (ManyToMany). Evita duplicados. */
    @Transactional
    public void registrarVisita(Long clienteId, Long atraccionId) {
        Atraccion atraccion = atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe"));

        atraccion.getVisitantes().add(clienteRepositorio.findById(clienteId).orElseThrow(()->new IllegalArgumentException("El id no existe")));
        atraccionRepositorio.save(atraccion);
    }

    // =====================================================================
    // ROMPER RELACIONES
    // =====================================================================

    public void quitarEncargado(Long atraccionId) {
        Atraccion atraccion = atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe"));
        atraccion.setTrabajadorACargo(null);
        atraccionRepositorio.save(atraccion);
    }

    @Transactional
    public void quitarTrabajadorDeAtraccion(Long trabajadorId, Long atraccionId) {
        Trabajador trabajador = trabajadorRepositorio.findById(trabajadorId).orElseThrow(()->new IllegalArgumentException("El id no existe"));

        trabajador.getAtraccionesTrabajo().remove(atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe")));
    }

    @Transactional
    public void quitarVisita(Long clienteId, Long atraccionId) {
        Atraccion atraccion = atraccionRepositorio.findById(atraccionId).orElseThrow(()->new IllegalArgumentException("El id no existe"));

        atraccion.getVisitantes().remove(clienteRepositorio.findById(clienteId).orElseThrow(()->new IllegalArgumentException("El id no existe")));
    }

    // =====================================================================
    // CONSULTAS
    // =====================================================================

    /** Atracciones cuyo precio sea menor o igual al indicado. */
    public List<Atraccion> buscarAtraccionesPorPrecioMaximo(Double precioMax) {
        return atraccionRepositorio.findByPrecioLessThan(precioMax);
    }

    /** Clientes que han visitado una atracción concreta. */
    public List<Cliente> buscarClientesDeAtraccion(Long atraccionId) {
        return clienteRepositorio.clientesDeAtraccion(atraccionId);
    }

    // =====================================================================
    // RETO N+1
    // =====================================================================

    /**
     * Devuelve un informe de TODAS las atracciones con: nombre, nombre del encargado,
     * número de visitantes y nombres de los trabajadores asignados.
     *
     * PASO 1: impleméntalo de la forma ingenua (findAll() y recorrer cada atracción
     *         accediendo a getTrabajadorACargo(), getVisitantes() y getTrabajadoresTrabajo()).
     *         Necesitarás @Transactional para que las colecciones LAZY se puedan cargar.
     *
     * PASO 2: activa spring.jpa.show-sql=true en application.properties, mete varias
     *         atracciones con relaciones y cuenta cuántas consultas SQL se lanzan.
     *
     * PASO 3: optimízalo para que se lance el mínimo de consultas posible.
     *         Compara el antes y el después.
     */
    @Transactional
    public List<InformeAtraccion> generarInformeAtracciones() {
        throw new UnsupportedOperationException("generarInformeAtracciones");
    }
}
