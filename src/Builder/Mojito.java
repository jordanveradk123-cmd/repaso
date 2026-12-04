package Builder;

import java.util.List;

public final class Mojito {

    private final String bebida;
    private final List<String> ingrendientes;

    public Mojito(String bebida, List<String> ingrendientes) {
        this.bebida = bebida;
        this.ingrendientes = ingrendientes;
    }

    public String Descripcion() {
        return "Pizza de tamaño: " + bebida + " con ingredientes: " + ingrendientes;

    }

}
