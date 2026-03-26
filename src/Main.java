public class Main {
    public static void main(String[] args) {

        Perro perro = new Perro("Firulais", "Labrador");
        Pajaro pajaro = new Pajaro("Piolin", 0.5);

        System.out.println(perro.getNombre());
        System.out.println(perro.hacerSonido());
        System.out.println(perro.moverse());
        perro.traerPelota();

        System.out.println();

        System.out.println(pajaro.getNombre());
        System.out.println(pajaro.hacerSonido());
        System.out.println(pajaro.moverse());
        pajaro.construirNido();
    }
}