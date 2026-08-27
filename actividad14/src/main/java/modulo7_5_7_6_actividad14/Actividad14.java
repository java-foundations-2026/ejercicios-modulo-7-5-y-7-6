package modulo7_5_7_6_actividad14;

public class Actividad14 {
	static class Capasity{
		private static int cont = 0;
		private static final int capMax = 100;
		
		public Capasity() {
			if(cont < capMax) {
				cont ++;
			}
		}
		
		public static int getCont() {
			return cont;
		}
		public static int getCapMax() {
			return capMax;
		}
		}
  public static void main(String[] args) {
    // TODO: limita el contador con una constante.
	  
	  for( int i = 0; i < 100; i++) {
		  Capasity cap = new Capasity();
	  }
	  
	  System.out.println("Capacidad máxima: " + Capasity.getCapMax());
	  System.out.println("Prisioneros: " + Capasity.getCont());

      if (Capasity.getCont() >= Capasity.getCapMax()) {
          System.out.println("Capacidad máxima alcanzada");
      }
  }
}
