package estudio.prueba.repositorios;

import estudio.prueba.modelos.Atraccion;
import estudio.prueba.modelos.InformeAtraccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AtraccionRepositorio extends JpaRepository<Atraccion, Long> {
    List<Atraccion> findByPrecioLessThanEqual(Double precioMax);

    //@Query("SELECT new estudio.prueba.modelos.InformeAtraccion(a.nombre, tc.nombre, SIZE(a.visitantes), ) FROM Atraccion a JOIN a.trabajadorACargo tc")
    //List<InformeAtraccion> seleccionarInfo();
}
