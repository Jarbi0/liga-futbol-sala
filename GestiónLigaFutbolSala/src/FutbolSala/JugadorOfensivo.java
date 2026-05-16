package FutbolSala;

import FutbolSala.Excepciones.GolesInvalidoException;

public class JugadorOfensivo extends Jugador implements Estadisticas{
	
	private int goles;
	
	
	
	public int getGoles() {
		return goles;
	}
	public void setGoles(int goles) {
		if(goles >=0) {
			this.goles = goles;
		}else throw new GolesInvalidoException("Goles invalidos");
	}



	public JugadorOfensivo(String nombre, int edad, int dorsal,int goles) {
		super(nombre, edad, dorsal);
		setGoles(goles);
		}
	
	
	public void mostrarInfo() {	
		super.mostrarInfo();
		System.out.println(" Goles totales de " + getNombre()+ ": " + getGoles() + ".");
	}
	
	
	
	
	
	@Override
	public void mostrarEstadisticas() {
		System.out.println("Jugador: " + getNombre() + "	|	Goles: " + getGoles() + "	|	Puntuacion: " + calcularPuntuacion());
		
	}
	@Override
	public double calcularPuntuacion() {
		return (getGoles() * 5);
	}
	
	
	
	
	
	}
