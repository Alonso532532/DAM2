package cosa.cosica.modelos;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Builder
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Plato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @ToString.Exclude
    @OneToMany(mappedBy = "platoPedido")
    List<Pedido> pedidos;

    @ManyToMany
    @JoinTable(
            name = "ingredientes_por_plato",
            joinColumns = @JoinColumn(name = "plato"),
            inverseJoinColumns = @JoinColumn(name = "ingrediente")
    )
    List<Ingrediente> ingredientes;
}
