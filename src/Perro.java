public class Perro extends Animal {

    private String raza;

    public Perro(String nombre, String raza) {
        super(nombre);
        this.raza = raza;
    }

    @Override
    public String hacerSonido() {
        return "Guau guau";
    }

    @Override
    public String moverse() {
        return "El perro corre";
    }

    public void traerPelota() {
        System.out.println(nombre + " está trayendo la pelota");
    }
}