package FutbolSala;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import FutbolSala.Excepciones.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Liga
		Liga primeraliga = new Liga("CopaLige");
		
		// Equipos:
		Equipo miki = new Equipo("Miki");
		Equipo looky = new Equipo("Looky");
		Equipo bobi = new Equipo("Bobi");
		
		// Lanzamos excepcion:
		try{
			// creamos jugadores
			Jugador juan22 = new JugadorDefensivo ("Juan", 29 , 22 , 15);
			Jugador mario1 = new JugadorDefensivo ("Mario", 26 , 1 , 9);
			Jugador andres13 = new JugadorOfensivo ("Andres", 24 , 13 , 7);
			Jugador andy24 = new Jugador ("Andy" , 25 , 24);
			Jugador lucas31 = new JugadorOfensivo ("Lucas" , 22 , 31 , 5);
			Jugador meme13 = new JugadorOfensivo ("Meme" , 24 , 13, 3);
			Jugador bob19 = new JugadorOfensivo ("Bob" , 24 , 19, 22);
			Jugador chili2 = new JugadorOfensivo ("Chili" , 24 , 2, 8);
			
			//añadimos equipos a la liga
			primeraliga.añadirEquipo(miki);
			primeraliga.añadirEquipo(looky);
			primeraliga.añadirEquipo(bobi);
			
			System.out.println("");
			
			//añadimos jugadores a equipos
			miki.aniadirJugador(andy24);
			miki.aniadirJugador(juan22);
			miki.aniadirJugador(meme13);
			looky.aniadirJugador(mario1);
			looky.aniadirJugador(lucas31);
			looky.aniadirJugador(andres13);
			looky.aniadirJugador(bob19);
			bobi.aniadirJugador(chili2);
			
			System.out.println("");
			
			//mostramos la liga
			primeraliga.mostrarEquipos();
			
			System.out.println("");
			
			//eliminamos jugador y un equipo
			looky.eliminarJugador(bob19);
			primeraliga.eliminarEquipo(bobi);
			
			
			System.out.println("");
			
			// mostramos estadisticas de un jugador
			((JugadorOfensivo) lucas31).mostrarEstadisticas();
			((JugadorDefensivo) mario1).mostrarEstadisticas();
			((JugadorOfensivo) andres13).mostrarEstadisticas();
			((JugadorDefensivo) juan22).mostrarEstadisticas();
			
			System.out.println("");
			
			//mostramos la liga
			primeraliga.mostrarEquipos();
			
			System.out.println("");
			
			//mostrarMayoresDe 25
			System.out.println("Mayores de 25 años: ");
			miki.mostrarMayoresDe(25);
			looky.mostrarMayoresDe(25);
			
			System.out.println("");
			
			//orden Dorsal
			System.out.println("Orden de dorsal: ");
			miki.ordenDorsal();
			looky.ordenDorsal();
			
			
			System.out.println("Puntuación total de Miki: " + miki.calcularPuntuacionTotal());
			System.out.println("Puntuación total de Looky: " + looky.calcularPuntuacionTotal());
			
					
		// excepciones:	
		}catch (NombreInvalidoException e) {
			System.out.println("Error: "+ e.getMessage());
		}catch (EdadInvalidoException e) {
			System.out.println("Error: "+ e.getMessage());
		}catch (DorsalInvalidoException e) {
			System.out.println("Error: "+ e.getMessage());
		}catch (ParadasInvalidoException e) {
			System.out.println("Error: "+ e.getMessage());
		}catch (GolesInvalidoException e) {
			System.out.println("Error: "+ e.getMessage());
		}catch (DorsalRepetidoException e){
			System.out.println("Error: " + e.getMessage());
		}catch (JugadorEliminadoNoEncontradoException e){
			System.out.println("Error: " + e.getMessage());
		}catch (EquipoVacio e){
			System.out.println("Error: " + e.getMessage());
		}catch (JugadorYaEnEquipoException e){
			System.out.println("Error: " + e.getMessage());
		}
	
		
		
		try {
			// Si no existe el fichero, lo crea vacío
			if(!Files.exists(Path.of("E:\\Java\\CursodeJava\\FutSallLiga.txt"))) {
				Files.createFile(Path.of("E:\\Java\\CursodeJava\\FutSallLiga.txt"));
			}	
		} catch (IOException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		
		primeraliga.guardarEnFichero("E:\\Java\\CursodeJava\\FutSallLiga.txt");	


	
	}

}
