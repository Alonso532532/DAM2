package consultasCoches.estudio.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Coche {
    @Id
    private String matricula;
    private String marca;
    private String modelo;
    private String color;

    private Double precio;

    @ManyToOne()
    @JoinColumn(name = "cliente_id")
    private Cliente cliente_id;

    @OneToMany(mappedBy = "coche_id")
    private List<Revision> revisiones;
}
