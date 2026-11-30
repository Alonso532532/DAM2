package cosa.cosica.repositorios;

import cosa.cosica.modelos.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlatoRepositorio extends JpaRepository<Plato, Long> {
}
