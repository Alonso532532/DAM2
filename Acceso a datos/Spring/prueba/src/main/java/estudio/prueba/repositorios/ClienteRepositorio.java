package estudio.prueba.repositorios;

import estudio.prueba.modelos.Atraccion;
import estudio.prueba.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
    @Query("SELECT c FROM Cliente c JOIN c.visita a WHERE a.id = :idAtr")
    List<Cliente> clientesDeAtraccion(@Param("idAtr") Long idAtr);
}
