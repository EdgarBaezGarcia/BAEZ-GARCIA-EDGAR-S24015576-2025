import java.util.Scanner;
public class PULSACIONES{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int edad;
	double pul;
	System.out.println("--Ingresa su edad para calcular sus pulsaciones--");
	edad = sc.nextInt();
	pul=(220-edad)/10;
	System.out.println("Numero de pulsaciones por cada 10 segundos: "+ pul);
	}
}
