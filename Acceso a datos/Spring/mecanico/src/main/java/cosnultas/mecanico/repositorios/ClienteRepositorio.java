package cosnultas.mecanico.repositorios;

import cosnultas.mecanico.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
    List<Cliente> findByCochesColorEquals(String color);
    List<Cliente> findByCochesPrecioGreaterThan(BigDecimal precio);

    @Query("SELECT c.ciudad, c.nif FROM Cliente c WHERE SIZE(c.coches) = (SELECT MAX(SIZE(c2.coches)) FROM Cliente c2)")
    List<String> clientesConMasCoches();

    Optional<Cliente> findByCochesMatriculaEquals(String matricula);
    Optional<Cliente> findByCochesRevisionesCodigoEquals(String matricula);
}
