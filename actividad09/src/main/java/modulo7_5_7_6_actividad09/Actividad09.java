package modulo7_5_7_6_actividad09;

public class Actividad09 {
	static class Guard{
		private String cel;
		private int cod;
		private boolean isOpen;
		
		//Constructor
		
		public Guard(String cel, int cod, boolean isOpen) {
			this.cel = cel;
			this.cod = cod;
			this.isOpen = isOpen;
		}
		
		public String getCel() {
			return cel;
		}
		public int getCod() {
			return cod;
		}
		public boolean getIsOpen() {
			return isOpen;
		}
		
		public void Displey(String celda, int codigo) {
			if (celda == cel && codigo == cod) {
				isOpen = true;
			}else {
				System.out.println("Incorrect code");
			}
			System.out.println("Guardia intenta abrir " + celda);
			System.out.println("Abierta: " + isOpen);
		}
	}
	
	
  public static void main(String[] args) {
    // TODO: crea Guard y delega la apertura.
	  Guard puerta = new Guard("A1", 1234, false);
	  puerta.Displey("A1", 1234);
  }
}
