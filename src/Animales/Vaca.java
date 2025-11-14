package Animales;

public class Vaca extends Animal {

    public Vaca(String nombre) {
        super(nombre, "Vaca");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Muuu muuu!");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Vaca: " + nombre + " - Produce leche y vive en la granja");
    }
}
