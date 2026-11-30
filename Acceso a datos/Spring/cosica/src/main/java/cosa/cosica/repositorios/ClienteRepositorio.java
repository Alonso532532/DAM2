package cosa.cosica.repositorios;

import cosa.cosica.modelos.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {
    public List<Cliente> findByEdadBetween(int e1, int e2);
}
