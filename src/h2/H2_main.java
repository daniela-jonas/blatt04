package h2;

public class H2_main {

	public static void main(String[] args) {
		
		boolean x = false;
		boolean y = false;
		boolean a = false;
		boolean b = false;
		boolean c = false;
		int input = 10; // 0, 1, 10, 11
		
		
		
		// declaring x
		switch (input) {
		case 10:
		case 11:
			x = true;
			break;
		default:
			x = false;
		}
		
		//declaring y
		switch (input) {
		case 1:
		case 11:
			y = true;
			break;
		default:
			y = false;
		}
		
		// declaring E1 (e1), E2 (e2) and E3 (e3) with x and y values
		boolean e1 = x; // x is true
		boolean e2 = y; // y is true
		boolean e3 = (x != y); // x and y are different
		
		// a = true: e1 AND e2
		a = e1 && e2;
		
		
		// b = true: e1 OR e3
		b = e1 || e3;
		
		// c:
		if(x && y) { // x = true AND y = true; c = false
			c = false;
		}
		else if (!x && y) { // x = false AND y = true; c = false
			c = false;
		}
		else { // everything else; c = true
			c = true;
		}
		
		
		
		
		System.out.println("x: " + x); 
		System.out.println("y: " + y);
		System.out.println("a: " + a); 
		System.out.println("b: " + b);
		System.out.println("c: " + c);
		 
		
	}

}
