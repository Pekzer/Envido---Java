package Envido;

import java.util.ArrayList;
import java.util.List;

public class Jugador {

    private ArrayList<Carta> mano;


    public Jugador() {
        mano = new ArrayList<Carta>();
    }
    
    
    public void clear() {
    	this.mano.clear();
    }
    public void agregarCarta(Carta carta) {
        mano.add(carta);
    }
    
    public void mostrarMano() {
    	System.out.println(mano.toString());
    }
    public Carta jugarCarta(int x) {
        Carta carta = mano.remove(x-1);
        return carta;
    }
    
    public int envido() {
    	// No se jugar al truco //

    	int envido=20;
    			;
    	if(this.mano.get(0).getPalo()==this.mano.get(1).getPalo()){
    		// 1 y 2 //
    		if(this.mano.get(2).getPalo()==this.mano.get(1).getPalo()) {
    			// 3 iguales //
    			envido+=this.mano.get(0).envido()+this.mano.get(1).envido()+this.mano.get(2).envido()-Math.min(Math.min(this.mano.get(0).envido(),this.mano.get(1).envido()),this.mano.get(2).envido());
    		}
    		else
    			envido+=this.mano.get(0).envido()+this.mano.get(1).envido();
    		
    	}else if(this.mano.get(0).getPalo()==this.mano.get(2).getPalo()) {
    		// 1 y 3
    		envido+=this.mano.get(0).envido()+this.mano.get(2).envido();
    	}else if(this.mano.get(1).getPalo()==this.mano.get(2).getPalo()) {
    		// 2 y 3
    		envido+=this.mano.get(2).envido()+this.mano.get(1).envido();
    	}else
    		envido+=Math.max(Math.max(this.mano.get(0).envido(),this.mano.get(1).envido()),this.mano.get(2).envido());
    	
    	return envido;
    }

}