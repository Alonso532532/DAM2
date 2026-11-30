package cosnultas.mecanico.modelos;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Revision {
    @Id
    private String codigo;

    private boolean cambio_filtro;
    private boolean cambio_aceite;

    private double coste;

    @ManyToOne
    @JoinColumn(name = "coche_id")
    private Coche coche_id;
}
