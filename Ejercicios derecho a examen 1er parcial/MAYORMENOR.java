import java.util.Scanner;
public class mayormenor{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double a, b, c;
	double mayor, menor, promedio;
	System.out.print("--Ingrese el primer valor: ");
	a = sc.nextDouble();
	System.out.print("--Ingrese el segundo valor: ");
	b = sc.nextDouble();
	System.out.print("--Ingrese el tercer valor: ");
	c = sc.nextDouble();
	if (a == b && b == c) {
	System.out.println("--Los tres valores son iguales.--");
	} else {
		if (a > b && a > c) {
		mayor = a;
		} else if (b > a && b > c) {
		mayor = b;
		} else {
		mayor = c;
		}
		if (a < b && a < c) {
		menor = a;
		} else if (b < a && b < c) {
		menor = b;
		} else {
		menor = c;
		}
	promedio = (a + b + c) / 3;
	System.out.println("El digito mayor es: " + mayor);
	System.out.println("El digito menor es: " + menor);
	System.out.println("El promedio de los digitos es: " + promedio);
		}
	}
}
