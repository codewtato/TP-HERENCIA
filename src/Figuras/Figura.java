package Figuras;

public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();

    public void mostrarInfo() {
        System.out.println(nombre + " - Area: " + calcularArea());
    }

    @Override
    public String toString() {
        return nombre + " (area=" + calcularArea() + ")";
    }
}
