import java.util.ArrayList;

public class Flota {

    private ArrayList<Dron> misDrones;

    public Flota() {
        misDrones = new ArrayList<>();
    }

    public ArrayList<Dron> getMisDrones() {
        return misDrones;
    }

    public void repararFlota() {
        for (Dron d : misDrones) {
            cambiarBateria(d, 100);
            intentarCambiarId(d.getId(), "DRON-REPARADO");
        }
    }

    private void cambiarBateria(Dron d, int nuevaCarga) {
        d.bateria=nuevaCarga;
    }

    private void intentarCambiarId(String idActual, String idNuevo) {
        idActual=idNuevo;
    }
}
