package p2;

public class P2_main {

	public static void main(String[] args) {
		
		int a = 1;
		int b = 2;
		int c = 30;
		int d = 45;
		
	    d = 0;
		
		if (a == b) {
			d++;
		}
		
		 if (a == b || a == c) {
	            d++;
	     }
		
		 if (a + b >= c) {
	            d++;
	        }

		 if (a + b + c > 99) {
			 d++;
		 }
		 
		 System.out.println("Startwerte: a=" + a + ", b=" + b + ", c=" + c);
	     System.out.println("d = " + d);
		 
	}
	
	
}
