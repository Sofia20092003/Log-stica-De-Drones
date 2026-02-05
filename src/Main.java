public class Main {
    public static void main(String[] args) {

        Flota flota = new Flota();

        flota.getMisDrones().add(new Cuadricoptero("DRON-1",40,4));
        flota.getMisDrones().add(new Cuadricoptero("DRON-2",60,4));

        flota.repararFlota();

        for (Dron d: flota.getMisDrones()) {
            System.out.println(d);
        }
    }
}
