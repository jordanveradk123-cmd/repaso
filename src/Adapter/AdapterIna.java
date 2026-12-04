package Adapter;

public class AdapterIna implements Cargador {

    private final CargadorIna cargadorIna;

    public AdapterIna(CargadorIna cargadorIna) {
        this.cargadorIna = cargadorIna;
    }

    @Override
    public void cargar() {
        cargadorIna.cargarBase();
    }

}
