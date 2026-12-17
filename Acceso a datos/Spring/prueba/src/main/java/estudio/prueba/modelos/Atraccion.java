package estudio.prueba.modelos;


import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Atraccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    private String nombre;
    private Integer intensidad;
    private Double precio;

    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    Trabajador trabajadorACargo;

    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST}, mappedBy = "atraccionesTrabajo")
    @Builder.Default
    List<Trabajador> trabajadoresTrabajo = new ArrayList<>();

    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    @Builder.Default
    @JoinTable(
            name = "clientes_atracciones",
            joinColumns = @JoinColumn(name = "atraccion_id"),
            inverseJoinColumns = @JoinColumn(name = "cliente_id")
    )
    List<Cliente> visitantes = new ArrayList<>();

}
