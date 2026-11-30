package cosa.cosica.repositorios;

import cosa.cosica.modelos.Cliente;
import cosa.cosica.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
    public List<Pedido> findByClienteEdadGreaterThan(int edad);
}
