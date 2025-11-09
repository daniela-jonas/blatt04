package h1;

public class H1_main {

	public static void main(String[] args) {
		int zone = 4;
		double price = 2.00;
		
		price = 2.00;
		
		switch (zone) {
		case 1:
			price += 0;
			break;
		case 2:
			price += 0.35;
			break;
		case 3:
		case 4:
			price += 0.85;
			break;
		case 5:
			price += 1.55;
			break;
		default:
			price = 4.00;
			break;
		}
		
		System.out.println("Zone: " + zone);
		System.out.println("Price: " + price + " euro");
		

	}

}
