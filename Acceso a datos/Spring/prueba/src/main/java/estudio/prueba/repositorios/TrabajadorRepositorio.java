package estudio.prueba.repositorios;

import estudio.prueba.modelos.Cliente;
import estudio.prueba.modelos.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrabajadorRepositorio extends JpaRepository<Trabajador, Long> {
}
