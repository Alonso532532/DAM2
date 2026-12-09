package mongo.demoSpringMongo.modelos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
// NO TIENE DATA
public class Direccion {
    private String calle;
    private String ciudad;
    private String codigoPostal;
}
