package modulo7_5_7_6_actividad15;

public class Actividad15 {
	static class Prison{
		private String name;
		private static int cont = 0;
		private int reserva;
		private boolean isOpen;
		private String door;
		private static final int capMax = 100;
		
		public Prison(String name, boolean isOpen, String door) {
			this.name = name;
			this.isOpen = isOpen;
			this.door = door;
			cont++;
			reserva = cont;
		}
		
		public String getName() {
			return name;
		}
		public boolean getIsOpen() {
			return isOpen;
		}
		public String getDoor() {
			return door;
		}
		public static int getCont() {
			return cont;
		}
		public int getReserva() {
			return reserva;
		}
		public static int getCapMax() {
			return capMax;
		}
		
		public void Display() {
			if(isOpen == false) {
				System.out.println("Incorrect code");
				System.out.println(door + " abierta: " + isOpen);
			} else {
				System.out.println("Guardia abre " + door);
				System.out.println(door + " abierta: " + isOpen);
			}
		}
	}
  public static void main(String[] args) {
    // TODO: implementa el sistema completo.
	  
	  Prison p1 = new Prison("Bubba", true, "A1");
	  Prison p2 = new Prison("Twitch ", false, "B2");
	  System.out.println("Total: " + Prison.getCont());
	  System.out.println("Reserva " + p1.getReserva() + ": " + p1.getName() + " - " + p1.getDoor());
	  System.out.println("Reserva " + p2.getReserva() + ": " + p2.getName() + " - " + p2.getDoor());
	  p1.Display();
	  p2.Display();
	  System.out.println("Capacidad máxima: " + Prison.getCapMax());
  }
}
