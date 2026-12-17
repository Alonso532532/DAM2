package org.iesch.ad.ExamenJpaApplication.modelos;

import jakarta.persistence.*;
import lombok.*;
import org.iesch.ad.ExamenJpaApplication.repositorios.DepartamentoRepositorio;
import org.iesch.ad.ExamenJpaApplication.repositorios.EmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private String puesto;
    private Double salario;

    @ManyToOne()
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

}
