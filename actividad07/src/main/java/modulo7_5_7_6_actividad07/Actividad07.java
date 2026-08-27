package modulo7_5_7_6_actividad07;

public class Actividad07 {
	
	static class Cell{
		private String cel;
		
	public Cell (String cel) {
		this.cel = cel;
	}
	
	public String getCel() {
		return cel;
	}
	}
	
	static class Prisoner{
		private String name;
		private Cell cel;
		
	public Prisoner (String name, Cell cel) {
		this.name = name;
		this.cel = cel;
	}
	
	public String getName() {
		return name;
	}
	
	public Cell getCel() {
		return cel;
	}
	}
  public static void main(String[] args) {
    // TODO: relaciona Prisoner y Cell.
	  Cell cel = new Cell("A1");
	  Prisoner p1 = new Prisoner("Bubba", cel);
	  System.out.println(p1.getName() + " - Celda " + p1.getCel().getCel());
  }
}
