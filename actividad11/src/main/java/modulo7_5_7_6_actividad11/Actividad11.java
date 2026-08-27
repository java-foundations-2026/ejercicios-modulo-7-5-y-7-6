package modulo7_5_7_6_actividad11;

public class Actividad11 {
	
	static class Prisoner{
		private String name;
		private static int countPrisioner = 0;
		private int reserva;
		
		public Prisoner(String name) {
			this.name = name;
			countPrisioner++;
			reserva = countPrisioner;
		}
		 public void Display() {
			 System.out.println(name + " reserva " + reserva);
		 }
		 
		 public static int getCountPrisoner() {
			 return countPrisioner;
		 }
	}
	
	 public static void main(String[] args) {

	        Prisoner p1 = new Prisoner("Bubba");
	        Prisoner p2 = new Prisoner("Twitch");

	        p1.Display();
	        p2.Display();

	        System.out.println("Total: " + Prisoner.getCountPrisoner());
	    }
}