package FutbolSala;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

import FutbolSala.Excepciones.*;

public class Equipo {
	private String nombre;
	ArrayList<Jugador> jugadores = new ArrayList<>();
	
	public Equipo(String nombre) {
		setNombre(nombre);
	}

	
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	
	
	public void aniadirJugador(Jugador jugador) {
		
		if (jugador.getEquipo() != null) {
			throw new JugadorYaEnEquipoException("El jugador " + jugador.getNombre() + " ya pertenece a " + jugador.getEquipo());
		}
		
		if(jugadores.stream()
			.anyMatch(j -> j.getDorsal() == jugador.getDorsal())) {	// devuelve true si algún elemento cumple la condición
			throw new DorsalRepetidoException ("Dorsal repetido en el equipo");	
		} 
		
		jugadores.add(jugador);
		jugador.setEquipo(this.nombre); // asigno el equipo al jugador
		System.out.println("El jugador " + jugador.getNombre() + " ha sido añadido al aquipo " + getNombre());
		
		
	}
	public void eliminarJugador(Jugador jugador) {
		if(jugadores.contains(jugador)) {
			jugadores.remove(jugador);
			System.out.println("El jugador " + jugador.getNombre() + " ha sido eliminado del equipo " + getNombre());
			jugador.setEquipo(null); // el jugador ya no tiene equipo
		} else throw new JugadorEliminadoNoEncontradoException ("El jugador no esta dentro de este equipo.");
	}
	public void mostrarPlantilla() {
		System.out.println("Jugadores del equipo " + getNombre() + ":");
		jugadores.stream()
			.forEach(j ->  {j.mostrarInfo();
			System.out.println();
			});
	}
	
	// edad mayor de  años
	public void mostrarMayoresDe(int edad) {
		jugadores.stream()
			.filter(j -> j.getEdad() > edad)
			.forEach(j -> j.mostrarInfo());
	}
	// ordenar por dorsal
	public void ordenDorsal() {
		jugadores.stream()
			.sorted((a , b) -> Integer.compare(a.getDorsal() , b.getDorsal()))
			.forEach(d -> {
				d.mostrarInfo(); 
				System.out.println("");
				});
	}
	
	public double calcularPuntuacionTotal() {
		return jugadores.stream()
			.mapToDouble(j -> j.calcularPuntuacion())
			.sum();
	}
	
	
	
	public List<String> guardarJugadoresEnFichero() {
		List<String> lineas = new ArrayList<>();
		lineas.add("Jugadores del equipo "+ getNombre() + ":" );
		for (Jugador j : jugadores) {
			lineas.add("- " +j.getNombre() + ", " + j.getEdad() + " años. Nº Dorsal: " + j.getDorsal());
		}
		lineas.add("");
			
		return lineas;
		
	}
	

}