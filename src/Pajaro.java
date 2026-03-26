public class Pajaro extends Animal {
    private double envergaduraAlas;

    public Pajaro(String nombre, double envergaduraAlas) {
        super(nombre);
        this.envergaduraAlas = envergaduraAlas;
    }

    @Override
    public String hacerSonido() {
        return "Pío pío";
    }

    @Override
    public String moverse() {
        return "El pájaro vuela";
    }

    public void construirNido() {
        System.out.println(nombre + " está construyendo un nido");
    }
}