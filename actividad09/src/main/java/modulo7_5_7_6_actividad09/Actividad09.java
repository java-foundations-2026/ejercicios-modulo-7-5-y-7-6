package modulo7_5_7_6_actividad09;

public class Actividad09 {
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
			}
		}
	}
	static class Prisoner {
		String name = "Bubba";
		
	}
	static class Guard {
		String name = "Bubba";
		
	}
  public static void main(String[] args) {
    // TODO: crea Guard y delega la apertura.
  }
}
