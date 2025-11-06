package p1;

public class P1_main {

	public static void main(String[] args) {
		
		int x = 3;
        System.out.println("Du hast eine " + x + " gewürfelt.");

        if (x == 1 || x == 4) {
            System.out.println("Gewonnen :)");
        } else if (x == 2) {
            System.out.println("Verloren, versuch es nochmal");
        } else if (x == 5) {
            System.out.println("Unentschieden");
        } else {
            System.out.println("Lage unklar...");
        } 
		
	}
	
	
}
