package Adapter;

public class AdapatadorANT implements Cargador {

    private final CargadorANT cargadorANT;

    public AdapatadorANT(CargadorANT cargadorANT) {
        this.cargadorANT = cargadorANT;
    }

    @Override
    public void cargar() {
        cargadorANT.cargarAnt();
    }

}
