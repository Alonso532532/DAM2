import java.util.List;

public class Pedido {
    private String codigo;
    private String cliente;
    private String categoria;
    private Double precio;
    private String estado;
    private List<String> productos;

    public Pedido(String codigo, String cliente, String categoria, Double precio, String estado, List<String> productos) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.categoria = categoria;
        this.precio = precio;
        this.estado = estado;
        this.productos = productos;
    }

    public Pedido() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<String> getProductos() {
        return productos;
    }

    public void setProductos(List<String> productos) {
        this.productos = productos;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "codigo='" + codigo + '\'' +
                ", cliente='" + cliente + '\'' +
                ", categoria='" + categoria + '\'' +
                ", precio=" + precio +
                ", estado='" + estado + '\'' +
                ", productos=" + productos +
                '}';
    }
}
