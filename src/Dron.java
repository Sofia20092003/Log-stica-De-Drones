public class Dron {

    protected String id;
    protected int bateria;

    public Dron(String id, int bateria) {
        this.id = id;
        this.bateria = bateria;
    }

    public String getId() {
        return id;
    }

    public int getBateria() {
        return bateria;
    }

    @Override
    public String toString() {
        return "Dron {id= "+id+"| bateria= "+bateria+"%}";
    }
}
