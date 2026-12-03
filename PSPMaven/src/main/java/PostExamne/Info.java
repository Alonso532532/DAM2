package PostExamne;

import java.io.Serializable;

public class Info implements Serializable {
    enum Tipo{CONEXION, MENSAJE, FIN_MENSAJE, DESCONEXION, LISTAR, ANADIR}

    Tipo tipo;
    String mensaje;

    public Info(String mensaje, Tipo tipo) {
        this.mensaje = mensaje;
        this.tipo = tipo;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }


}
