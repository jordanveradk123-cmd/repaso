package Builder;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class BuilderMojito {

    private String bebida;
    private Set<String> ingrendientes;

    public BuilderMojito() {
        this.bebida = "Gran Malo";
        this.ingrendientes = new LinkedHashSet<>();
        this.ingrendientes.add("Tamarindo");

    }

    public BuilderMojito setBebida(String bebida) {
        this.bebida = bebida;
        return this;

    }

    public BuilderMojito addIngredientes(String ing) {
        this.ingrendientes.add(ing);
        return this;
    }

    public Mojito build() {
        return new Mojito(bebida, ingrendientes.stream().toList());
    }

}
