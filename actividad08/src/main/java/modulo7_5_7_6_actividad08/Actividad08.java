package modulo7_5_7_6_actividad08;

public class Actividad08 {
	static class OpenDoor{
		private int cod;
		private boolean isOpen;
		
		public OpenDoor(int cod, boolean isOpen) {
			this.cod = cod;
			this.isOpen = isOpen;
		}
		
		public int getCod() {
			return cod;
		}
		public boolean getIsOpen() {
			return isOpen;
		}
		
		public void Display(int codigo) {
			if(codigo == cod) {
				isOpen = true;
				
			}else {
				System.out.println("Incorrect code");
			}
			System.out.println("Abierta: " + isOpen);
		}
	}
  public static void main(String[] args) {
    // TODO: protege la apertura con código.
	  OpenDoor door = new OpenDoor(1122, false);
	  			door.Display(1111);
	  			door.Display(1122);
  }
}
