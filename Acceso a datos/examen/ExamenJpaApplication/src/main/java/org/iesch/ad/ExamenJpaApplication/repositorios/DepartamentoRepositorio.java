package org.iesch.ad.ExamenJpaApplication.repositorios;

import org.iesch.ad.ExamenJpaApplication.modelos.Departamento;
import org.iesch.ad.ExamenJpaApplication.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepositorio extends JpaRepository<Departamento, Long> {
}
