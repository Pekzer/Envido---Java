package Envido;

public class Test {

	 public static void main(String[] args) {
		 
		 Truco t1 = new Truco();
		 
		 t1.repartir();
		 t1.jugadores.get(0).mostrarMano();
		 t1.jugadores.get(1).mostrarMano();
		 
		 System.out.println(t1.jugadores.get(0).envido());
		 System.out.println(t1.jugadores.get(1).envido());
		 t1.envido();
	       
		 Truco t2 = new Truco();
		 
		 t2.repartir();
		 t2.jugadores.get(0).mostrarMano();
		 t2.jugadores.get(1).mostrarMano();
		 
		 System.out.println(t2.jugadores.get(0).envido());
		 System.out.println(t2.jugadores.get(1).envido());
		 t2.envido();
		 
		 t2.repartir();
		 t2.jugadores.get(0).mostrarMano();
		 t2.jugadores.get(1).mostrarMano();
		 
		 System.out.println(t2.jugadores.get(0).envido());
		 System.out.println(t2.jugadores.get(1).envido());
		 t2.envido();
	    }
}
