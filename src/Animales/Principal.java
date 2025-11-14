package Animales;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Mishi"));
        animales.add(new Vaca("Lola"));
        animales.add(new Perro("Firulais"));
        animales.add(new Gato("Pelusa"));

        System.out.println("=== Granja de Animales ===\n");

        System.out.println("--- Sonidos de los Animales ---");
        for (Animal animal : animales) {
            animal.hacerSonido();
        }

        System.out.println("\n--- Descripción de cada Animal ---");
        for (Animal animal : animales) {
            animal.describirAnimal();
        }

        System.out.println("\n--- Resumen con toString ---");
        for (Animal animal : animales) {
            System.out.println("- " + animal.toString());
        }
    }
}
