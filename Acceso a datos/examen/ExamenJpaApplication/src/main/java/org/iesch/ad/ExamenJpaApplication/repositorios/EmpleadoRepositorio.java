package org.iesch.ad.ExamenJpaApplication.repositorios;

import org.iesch.ad.ExamenJpaApplication.modelos.Empleado;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {

    List<Empleado> findBySalarioGreaterThan(Double salario);

    List<Empleado> findByDepartamentoNombreEquals(String nombre);

    @EntityGraph(attributePaths = "departamento")
    @Query("SELECT e FROM Empleado e")
    List<Empleado> empleadosConSuDepartamento();

}
