package modulo7_5_7_6_actividad10;

public class Actividad10 {
	static class Prisoner {
		  private String name;
		  private double heigth;
		  private int sentence;
		  private String cel;
		  
		  //Constructor
		  Prisoner(String name, double heigth, int sentence, String cel){
			  this.name = name;
			  this.heigth = heigth;
			  this.sentence = sentence;
			  this.cel = cel;
		  }
		  public String getName() {
			  return name;
		  }
		  public double getHeigth() {
			  return heigth;
		  }
		  public int getSentence() {
			  return sentence;
		  }
		  public String getCe() {
			  return cel;
		  }
	  }
  public static void main(String[] args) {
	  
    // TODO: encapsula todos los campos.
	  Prisoner prisionero = new Prisoner("Bubba", 1.75, 4, "A1");
	  System.out.println(prisionero.getName() + ": " + prisionero.getHeigth() + ", " + prisionero.getSentence() + ", " + prisionero.getCe());
  }
}
