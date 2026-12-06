package software;

public class Calculadora {

	public static double sumar(double a, double b) {
		return a + b;
	}
	
	public static double restar(double a, double b) {
		return a - b;
	}
	
	public static double potencia(double base, int exponente) {
		return (exponente - 1) * (base * base);
		
	}
	
	public static boolean esPar(int numero) {
		if(numero % 2 == 0) {
			return true;
		}	else {
			return false;
		}
	}
	
	
	public static double dividir(double a, double b) {
		if(b == 0) {
			System.out.println("Divisor cero");
		}	
		return a / b;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Calculadora GitHub");
		System.out.println("Suma: " + sumar(8,4));
		System.out.println("Es par " + esPar(4));
		System.out.println("Potencias " + potencia(30,2));

	}

}
