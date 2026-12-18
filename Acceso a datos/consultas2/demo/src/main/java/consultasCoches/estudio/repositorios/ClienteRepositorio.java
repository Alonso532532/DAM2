package consultasCoches.estudio.repositorios;

import consultasCoches.estudio.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    List<Cliente> findByCochesColorEquals(String color);

    List<Cliente> findByCochesPrecioGreaterThan(BigDecimal precio);

    @Query("SELECT c.nombre, c.nif, c.ciudad FROM Cliente c WHERE SIZE(c.coches) IN (SELECT MAX(SIZE(c2.coches)) FROM Cliente c2)")
    List<String> conMasCohces();

    Optional<Cliente> findByCochesMatriculaEquals(String matricula);

    Optional<Cliente> findByCochesRevisionesCodigoEquals(String codigo);

}
