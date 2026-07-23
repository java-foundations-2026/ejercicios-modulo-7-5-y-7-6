package modulo7_5_7_6_actividad03;

public class Actividad03 {
  static class Prisoner {
    public int bookingNumber = 1;

    public void display() {
      System.out.println("Reserva: " + bookingNumber);
    }
  }

  public static void main(String[] args) {
	  Prisoner pr1 = new Prisoner();
    pr1.display();
  }
}
