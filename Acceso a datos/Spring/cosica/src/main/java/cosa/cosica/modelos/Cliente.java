package cosa.cosica.modelos;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int edad;

    @ToString.Exclude
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.REMOVE)
    Pedido pedido;

}
