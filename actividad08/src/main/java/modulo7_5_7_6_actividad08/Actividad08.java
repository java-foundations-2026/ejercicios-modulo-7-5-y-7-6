package modulo7_5_7_6_actividad08;

public class Actividad08 {
	static class Cell {
		String celda = "A1";
		boolean abierta = false;
		String code = "1234";
		public void isOpen(String a) {
			if (a.equals(code)) {
				if (abierta == false) {
					abierta = true;
				}else {
					abierta = false;
				}
			    System.out.println("Abierta: " + abierta);
			}else {

			    System.out.println("Incorrect code");
			    System.out.println("Abierta: " + abierta);
			}
		}
	}
  public static void main(String[] args) {
	  	
	    Cell cl = new Cell();
	    cl.isOpen("1111");
	    cl.isOpen("1234");
  }
}
