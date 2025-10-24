import java.util.Scanner;
public class CALIFICACION{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	double cal1,cal2,cal3,total,prom;
	System.out.println("--Ingresa tu primera calificacion:");
	cal1=sc.nextDouble();
	System.out.println("--Ingresa tu segunda calificacion:");
	cal2=sc.nextDouble();
	System.out.println("--Ingresa tu tercera calificacion:");
	cal3=sc.nextDouble();
	total=cal1+cal2+cal3;
	prom=total/3;
	System.out.println("--Tu promedio Final es de :"+prom);
	}
}
