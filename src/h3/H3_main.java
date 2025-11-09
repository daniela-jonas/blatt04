package h3;

public class H3_main {

	public static void main(String[] args) {
		float celsiusFloat = 14.2f;
		float fahrenheitFloat = 0.0f;
		double celsiusDouble = 14.2;
		double fahrenheitDouble = 7.00;
		
		// Float Umrechnung;
		fahrenheitFloat = celsiusFloat * 9f / 5f + 32f; // calculations happen in float instead of switching to double.
		
		// Double Umrechnung:
		fahrenheitDouble = celsiusDouble * 9.0 / 5.0 + 32.0; // calculations stay in double.
		
		
		System.out.println("Float - Berechnung"); System.out.println("Celsius: " +
		celsiusFloat + " = Fahrenheit: " + fahrenheitFloat);
		  
		System.out.println("Double - Berechnung"); System.out.println("Celsius: " +
		celsiusDouble + " = Fahrenheit: " + fahrenheitDouble);
		 

	}

}
