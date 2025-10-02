package Envido;

import java.util.ArrayList;

public class Truco {
	private Mazo mazo;
	ArrayList<Jugador> jugadores;
	
	public Truco() {
		this.mazo=new Mazo();
		mazo.shuffle();
		this.jugadores= new ArrayList<Jugador>();
		this.jugadores.add(new Jugador());
		this.jugadores.add(new Jugador());
		
	}
	public void repartir() {
		this.jugadores.get(0).clear();
		this.jugadores.get(1).clear();
		for(int i=0;i<3;i++) {
			this.jugadores.get(0).agregarCarta(this.mazo.darCarta());
			this.jugadores.get(1).agregarCarta(this.mazo.darCarta());
		}
		
	}
	
	public void envido() {
		if(this.jugadores.get(0).envido()>=this.jugadores.get(1).envido()) 
			System.out.println("Gana jugador 1");
		else
			System.out.println("Gana jugador 2");
		
	}
}