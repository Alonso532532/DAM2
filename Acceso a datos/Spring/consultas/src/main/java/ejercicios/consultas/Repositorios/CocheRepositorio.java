package ejercicios.consultas.Repositorios;

import ejercicios.consultas.Modelos.Cliente;
import ejercicios.consultas.Modelos.Coche;
import ejercicios.consultas.records.CocheRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CocheRepositorio extends JpaRepository<Coche, String> {
    @Query("SELECT c FROM Coche c WHERE SIZE(c.revisiones) = (select MIN(SIZE(c2.revisiones)) FROM Coche c2)")
    List<Coche> cochesConMenosRevisiones();

    @Query("SELECT new ejercicios.consultas.records.CocheRecord(c.matricula, SIZE(c.revisiones)) FROM Coche c")
    List<CocheRecord> infoCoches();

    @Query("SELECT c.cliente_id FROM Coche c WHERE c.matricula = :matricula")
    Optional<Cliente> clientePropietario(@Param("matricula") String matricula);

}
