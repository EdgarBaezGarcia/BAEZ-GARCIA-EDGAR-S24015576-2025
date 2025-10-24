import java.util.Scanner;
public class DESCUENTO{
	public static void main(String [] args){
	Scanner sc= new Scanner(System.in);
	double total,des,tf;
	int num;
	System.out.println("--Ingrese el total de la comrpra:");
	total =sc.nextDouble();
	System.out.println("--Escriba su numero al azar");
	num= sc.nextInt();
	if(num<74){
		des=total*0.15;
		tf=total-des;
	}else{
		des=total*0.20;
		tf=total-des;
	}
	System.out.println("Descuento aplicado: $" + des);
	System.out.println("Uste solo pagara: $" + tf);
	}
}