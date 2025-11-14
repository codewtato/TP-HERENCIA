/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vehiculos;

public class Auto extends Vehiculos {
	private int cantidadPuertas;

	public Auto(String marca, String modelo, int cantidadPuertas) {
		super(marca, modelo);
		this.cantidadPuertas = cantidadPuertas;
	}

	public int getPuertas() {
		return cantidadPuertas;
	}

	public void setPuertas(int cantidadPuertas) {
		this.cantidadPuertas = cantidadPuertas;
	}

	@Override
	public void mostrarInfo() {
		super.mostrarInfo();
		System.out.println("Cantidad de puertas: " + cantidadPuertas);
	}

	@Override
	public String toString() {
		return super.toString().replace("}", ", puertas=" + cantidadPuertas + "}");
	}

}
