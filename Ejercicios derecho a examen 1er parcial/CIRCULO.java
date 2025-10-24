import java.util.Scanner;
public class CIRCULO{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	double l,a;
	System.out.println("--- Igrese el radio de su circulo para calcular su longitud y área ---");
	double r = sc.nextDouble();
	l= (2*3.1416)*r;
	a= 3.1416*(r*r);
	System.out.println("La longitud de su circulo es : " + l);
	System.out.println("El area de su circulo es : " + a);
	}
}


	