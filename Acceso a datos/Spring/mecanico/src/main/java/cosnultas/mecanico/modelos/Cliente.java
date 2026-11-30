package cosnultas.mecanico.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@ToString
public class Cliente {
    @Id
    private Long id;

    @Column(unique = true)
    private String nif;

    private String nombre;
    private String direccion;
    private String ciudad;

    private String telefono;

    @ToString.Exclude
    @OneToMany(mappedBy = "cliente_id", cascade = CascadeType.REMOVE)
    @Builder.Default
    List<Coche> coches = new ArrayList<>();
}
