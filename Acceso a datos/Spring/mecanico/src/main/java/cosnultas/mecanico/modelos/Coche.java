package cosnultas.mecanico.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Coche {
    @Id
    private String matricula;

    private String marca;
    private String modelo;
    private String color;
    private BigDecimal precio;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    Cliente cliente_id;

    @ToString.Exclude
    @OneToMany(mappedBy = "coche_id", cascade = CascadeType.REMOVE)
    @Builder.Default
    List<Revision> revisiones = new ArrayList<>();
}
