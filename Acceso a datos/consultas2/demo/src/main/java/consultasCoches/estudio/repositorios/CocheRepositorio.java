package consultasCoches.estudio.repositorios;

import consultasCoches.estudio.modelos.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepositorio extends JpaRepository<Coche, String> {
    //@Query("SELECT c FROM Coche c WHERE SIZE(c.revisiones) IN (SELECT MIN(SIZE(c2.revisiones)) FROM Coche c2)")
    @Query("SELECT c FROM Coche c ORDER BY SIZE(c.revisiones) LIMIT 1")
    List<Coche> conMenosRevisiones();

    @Query("SELECT c.matricula, SIZE(c.revisiones) FROM Coche c")
    List<String> infoCoches();
}
