package consultasCoches.estudio.repositorios;

import consultasCoches.estudio.modelos.Cliente;
import consultasCoches.estudio.modelos.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevisionRepositorio extends JpaRepository<Revision, String> {
}
