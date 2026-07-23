package modulo7_5_7_6_actividad07;

public class Actividad07 {
	static class Prisoner {
		String name = "Bubba";
		String celda = "A1";
		boolean abierta = false;
	}
  public static void main(String[] args) {
    Prisoner pr = new Prisoner();
    System.out.print(pr.name + " - Celda " + pr.celda);
  }
}
