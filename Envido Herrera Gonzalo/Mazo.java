package Envido;

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
	private ArrayList<Carta> lista;
	
	public Mazo() {
		String[] Palos= {"Espada","Basto","Oro","Copa"};
		lista=new ArrayList<Carta>();
		for(String palo : Palos) {
			for(int i=1;i<11;i++) {
				if(i<8) 
					lista.add(new Carta(i,palo));
				else
					lista.add(new Carta(i+2,palo));
			}
		}
	}
	
	public Carta darCarta() {
		return (lista.remove(0));
	}
	public void shuffle() {
		Collections.shuffle(this.lista);
	}
	public String toString() {
		return this.lista.toString();
	}
}
