package FutbolSala;

import FutbolSala.Excepciones.ParadasInvalidoException;

public class JugadorDefensivo extends Jugador implements Estadisticas{

	int paradas;
	
	
	public int getParadas() {
		return paradas;
	}
	public void setParadas(int paradas) {
		if(paradas >=0) {
			this.paradas = paradas;
		}else throw new ParadasInvalidoException("Paradas invalidas");
	}

	public JugadorDefensivo(String nombre, int edad, int dorsal,int paradas) {
		super(nombre, edad, dorsal);
		setParadas(paradas);
	}
	
	
	
	public void mostrarInfo() {	
		super.mostrarInfo();
		System.out.println(" Paradas totales de " + getNombre()+ ": " + getParadas() + ".");
	}
	
	
	
	
	
	@Override
	public void mostrarEstadisticas() {
		System.out.println("Jugador: " + getNombre() + "	|	Paradas: " + getParadas() + "	|	Puntuacion: " + calcularPuntuacion());
		
	}
	@Override
	public double calcularPuntuacion() {
		return (getParadas() * 3);
	}
	
	
	
}