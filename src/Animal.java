public abstract class Animal extends Acciones {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }


    public abstract String hacerSonido();

    public abstract String moverse();
}