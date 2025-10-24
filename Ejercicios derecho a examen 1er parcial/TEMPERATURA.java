import java.util.Scanner;
public class TEMPERATURA{	
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	double c,f,k;
	System.out.println("--Ingrese su temperatura para realizar su conversion--");
	c = sc.nextDouble();
	f= (c*9/5) + 32;
	k= c + 273.15;
	System.out.println("La temperatura en grados Fahrenheit es : " + f + "°");
	System.out.println("La temperatura en grados Kelvin es : " + k + "°");
	}
}