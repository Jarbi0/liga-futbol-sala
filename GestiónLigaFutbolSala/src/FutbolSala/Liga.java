package FutbolSala;

import FutbolSala.Excepciones.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Liga {

	private String nombre;
	HashMap<String, Equipo> equipos = new HashMap<>();
	
	
	public Liga(String nombre) {
		setNombre(nombre);
	}
	

	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public void añadirEquipo(Equipo equipo) {
		
		equipos.put(equipo.getNombre(), equipo);
		
	
		System.out.println("El equipo " + equipo.getNombre() + " ha sido añadido a la liga " + getNombre());
	}
	
	public void eliminarEquipo(Equipo equipo) {
		equipos.remove(equipo.getNombre());
		System.out.println("El equipo " + equipo.getNombre() + " ha sido eliminado de la liga " + getNombre());
	}
	
	public void mostrarEquipos() {
		if(!equipos.isEmpty()) {
			for(String clave : equipos.keySet()) {
				equipos.get(clave).mostrarPlantilla();
			}
		}else throw new EquipoVacio("El equipo esta vacio.");
	}


	
	
	public void guardarEnFichero(String ruta) {
	    try {
	        List<String> lineas = new ArrayList<>();
	        for (String clave : equipos.keySet()) {
	            Equipo e = equipos.get(clave);
	            lineas.add("Equipo: " + e.getNombre() + " de la liga " + getNombre() + ".");
	            lineas.add("Puntuación: " + e.calcularPuntuacionTotal());
	            lineas.addAll(e.guardarJugadoresEnFichero());
	            lineas.add("");
	        }
	        
	  
	        
	        
	        
	        Files.write(Path.of(ruta), lineas ,StandardOpenOption.APPEND);
	
	    } catch (IOException e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	


}

