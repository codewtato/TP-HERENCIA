package Figuras;

public class Principal {
	public static void main(String[] args) {
		Figura[] figuras = new Figura[] {
			new Circulo("Circulo A", 2.5),
			new Rectangulo("Rectangulo B", 3.0, 4.0),
			new Circulo("Circulo C", 1.2)
		};

		for (Figura f : figuras) {
			f.mostrarInfo();
		}
	}
}
