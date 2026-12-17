package estudio.prueba.modelos;

import java.util.List;

public record InformeAtraccion(String nombre,
                               String nombreEncargado, // null si no tiene encargado
                                int numVisitantes,
                               List<String> nombresTrabajadores) { }
