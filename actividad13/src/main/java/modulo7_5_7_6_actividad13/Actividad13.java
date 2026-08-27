package modulo7_5_7_6_actividad13;

public class Actividad13 {
	
	static class Reserva{
		private static int cont = 0;
		private int reserva;
		
		public Reserva() {
			cont++;
			reserva = cont;
		}
		
		public static int getCont() {
			return cont;
		}
		public  int getReserva() {
			return reserva;
		}
	}
	
  public static void main(String[] args) {
    // TODO: compara estado de instancia y estático.
	  Reserva r1 = new Reserva();
	  Reserva r2 = new Reserva();
	  Reserva r3 = new Reserva();
	  System.out.println("Reservas: " + r1.getReserva() + ", " + r2.getReserva() + ", " + r3.getReserva());
	  System.out.println("Contador compartido: " + Reserva.getCont());
  }
}
