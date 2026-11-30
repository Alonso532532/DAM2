package cosnultas.mecanico.repositorios;

import cosnultas.mecanico.modelos.Coche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CocheRepositorio  extends JpaRepository<Coche, String> {
    @Query("SELECT c FROM Coche c ORDER BY SIZE(c.revisiones) LIMIT 1")
    List<Coche> cocheConMenosRevisiones();

    @Query("SELECT c.matricula, SIZE(c.revisiones) FROM Coche c")
    List<String> matriculaYNumeroDeRevisiones();
}
