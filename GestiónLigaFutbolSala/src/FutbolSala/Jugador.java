package FutbolSala;

import FutbolSala.Excepciones.*;


public class Jugador {
	
	private String nombre;
	private int edad;
	private int dorsal;
	private String equipo = null; // null significa que no tiene equipo
	
	
	public Jugador (String nombre, int edad, int dorsal) {
		setNombre(nombre);
		setEdad(edad);
		setDorsal(dorsal);
	}
	

	
	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}


	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if(nombre != null && !nombre.isEmpty()) {
			this.nombre = nombre;
		}else throw new NombreInvalidoException("Nombre invalido");
	}


	public int getEdad() {
		return edad; 
	}
	public void setEdad(int edad) {
		if(edad <100 && edad >0) {
			this.edad = edad;
		}else throw new EdadInvalidoException("Edad invalido");
	}


	public int getDorsal() {
		return dorsal;
	}

	public void setDorsal(int dorsal) {
		if(dorsal <100 && dorsal >0) {
			this.dorsal = dorsal;
		}else throw new DorsalInvalidoException("Dorsal invalida");
	}

	

	public void mostrarInfo() {
		System.out.print(nombre + ", "+ edad + " años. Num. dorsal: " + dorsal + ".");
	}

	public double calcularPuntuacion() {
	    return 0;
	}

	

}
