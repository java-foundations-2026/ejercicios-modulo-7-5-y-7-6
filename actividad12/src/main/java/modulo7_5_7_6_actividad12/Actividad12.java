package modulo7_5_7_6_actividad12;

public class Actividad12 {
	static class Counter{
		private static int cont;
		
		public Counter () {
			cont ++;
		}
		
		 public static int getCont() {
			return cont;
		}
	}
  public static void main(String[] args) {
    // TODO: encapsula y consulta el contador.
	  
	  System.out.println("Antes: " + Counter.getCont());
	  Counter cont1 = new Counter();
	  Counter cont2 = new Counter();
	  System.out.println("Después: " + Counter.getCont());
  }
}
