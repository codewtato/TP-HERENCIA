package Empleados;

public abstract class Empleado {
    protected String nombre;
    protected String id;

    public Empleado(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    // método abstracto que deben implementar las subclases
    public abstract double calcularSueldo();

    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " (ID: " + id + ") - Sueldo: $" + calcularSueldo());
    }

    @Override
    public String toString() {
        return nombre + " (ID: " + id + ", sueldo=$" + calcularSueldo() + ")";
    }
}
