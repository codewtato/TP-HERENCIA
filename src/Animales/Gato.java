package Animales;

public class Gato extends Animal {

    public Gato(String nombre) {
        super(nombre, "Gato");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau miau!");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Gato: " + nombre + " - Es independiente y elegante");
    }
}
