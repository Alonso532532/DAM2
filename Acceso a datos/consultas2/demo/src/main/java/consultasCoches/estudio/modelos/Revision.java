package consultasCoches.estudio.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Revision {
    @Id
    private String codigo;
    private Boolean cambio_filtro;
    private Boolean cambio_aceite;
    private Double coste;

    @ManyToOne()
    @JoinColumn(name = "coche_id")
    private Coche coche_id;

}
