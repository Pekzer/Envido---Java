package Envido;

public class Carta {

    private int numero;
    private String palo;
    

    public Carta(int numero, String palo) {
        this.numero = numero;
        this.palo = palo;
    }

    public int getValor() {
        return numero;
    }

    public String getPalo() {
        return palo;
    }
    
    public String toString() {
    	return (this.numero +" de "+ this.palo);
    }
    
    public int envido() {
    	if(this.numero>7) 
    		return 0;
    	else
    		return this.numero;
    }
}