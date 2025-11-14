package Animales;

public class Perro extends Animal {

    public Perro(String nombre) {
        super(nombre, "Perro");
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }

    @Override
    public void describirAnimal() {
        System.out.println("Perro: " + nombre + " - Es el mejor amigo del hombre");
    }
}
