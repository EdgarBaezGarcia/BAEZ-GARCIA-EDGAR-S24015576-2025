import java.util.Scanner;
public class DESCUENTOSEC {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double total, descuento, totalfinal;
	System.out.println("--Ingrese el total de su compra:");
	total=sc.nextDouble();
	descuento=total*0.15;
	totalfinal=total-descuento;
	System.out.println("--El total que debera pagar con un descuento de 15% es de :$"+totalfinal);
	}
}