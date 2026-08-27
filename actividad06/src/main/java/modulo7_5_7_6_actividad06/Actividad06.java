package modulo7_5_7_6_actividad06;

public class Actividad06 {
	
	static class Cell {
		private String cel;
		private boolean isOpen;

	//Constructor
	
	public Cell(String cel, boolean isOpen) {
		this.cel = cel;
		this.isOpen = isOpen;
		}
	
	public String getCel() {
		return cel;
	}
	
	public boolean getIsOpen() {
		return isOpen;
	}
	
	}
	
  public static void main(String[] args) {
    // TODO: crea Cell encapsulada.
	  Cell celda = new Cell("A1", false);
	  
	  System.out.println("Celda: " + celda.getCel());
	  System.out.println("Abierta: " + celda.getIsOpen());
  }
}
