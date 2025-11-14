package Empleados;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Ana García", "E001", 3000.0, 500.0));
        empleados.add(new EmpleadoTemporal("Carlos López", "T001", 25.0, 80));
        empleados.add(new EmpleadoPlanta("María Pérez", "E002", 3500.0, 700.0));
        empleados.add(new EmpleadoTemporal("Juan Rodríguez", "T002", 30.0, 100));

        System.out.println("=== Lista de Empleados ===");
        for (Empleado e : empleados) {
            e.mostrarInfo();
        }

        System.out.println("\n=== Clasificacion con instanceof ===");
        int plantaCount = 0;
        int temporalCount = 0;
        double sueldoTotalPlanta = 0;
        double sueldoTotalTemporal = 0;

        for (Empleado e : empleados) {
            if (e instanceof EmpleadoPlanta) {
                plantaCount++;
                sueldoTotalPlanta += e.calcularSueldo();
                System.out.println("- Planta: " + e.getNombre() + " ($" + e.calcularSueldo() + ")");
            } else if (e instanceof EmpleadoTemporal) {
                temporalCount++;
                sueldoTotalTemporal += e.calcularSueldo();
                System.out.println("- Temporal: " + e.getNombre() + " ($" + e.calcularSueldo() + ")");
            }
        }

        System.out.println("\n=== Resumen ===");
        System.out.println("Empleados de planta: " + plantaCount + " (total: $" + sueldoTotalPlanta + ")");
        System.out.println("Empleados temporales: " + temporalCount + " (total: $" + sueldoTotalTemporal + ")");
        System.out.println("Total general: $" + (sueldoTotalPlanta + sueldoTotalTemporal));
    }
}
