import java.util.Scanner;
public class CONVERSOR{
	public static void main(String []args){
	Scanner sc = new Scanner(System.in);
	double pulg,ft;
	System.out.println("-- Ingrese la cantidad de metros que desea convertir --");
	double mt = sc.nextDouble();
	ft= mt*3.28084;
	pulg = mt*39.3701;
	System.out.println("La cantidad de metros a pies es : " + ft + " ft.");
	System.out.println("La cantidad de metros a pulgadas es : " + pulg + " pulgadas.");
	}
}