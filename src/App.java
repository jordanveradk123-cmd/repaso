import Adapter.AdapatadorANT;
import Adapter.AdapterIna;
import Adapter.Cargador;
import Adapter.CargadorANT;
import Adapter.CargadorIna;
import Builder.BuilderMojito;
import Builder.Mojito;
import State.Semaforo;

public class App {
    public static void main(String[] args) throws Exception {
        // runBuilder();
        // runState();
        runAdapater();
    }

    private static void runAdapater() {
        CargadorANT cAntiguo = new CargadorANT();
        Cargador c1 = new AdapatadorANT(cAntiguo);

        CargadorIna cInalambrico = new CargadorIna();
        Cargador c2 = new AdapterIna(cInalambrico);

        c1.cargar();
        c2.cargar();
    }

    private static void runState() {
        Semaforo semaforo = new Semaforo();

        System.out.println(semaforo.color());

        semaforo.avanzar();

        System.out.println(semaforo.color());

        try {
            Thread.sleep(3000);

        } catch (Exception e) {

            System.out.println("ERROR");

        } finally {
            semaforo.avanzar();
            System.out.println(semaforo.color());
        }
    }

    private static void runBuilder() {
        System.out.println("Builder");
        Mojito mojito = new BuilderMojito().setBebida("tamarindo").addIngredientes("cola").build();
        System.out.println(mojito.Descripcion());
    }
}
