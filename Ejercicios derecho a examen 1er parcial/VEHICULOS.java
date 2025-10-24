import java.util.Scanner;
public class VEHICULOS{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	Double v1,v2,v3,v4,vf,com;
	System.out.println("Ingrese la cantidad de la venta 1 : ");
	v1=sc.nextDouble();
	System.out.println("Ingrese la cantidad de la venta 2 : ");
	v2=sc.nextDouble();
	System.out.println("Ingrese la cantidad de la venta 3 : ");
	v3=sc.nextDouble();
	System.out.println("Ingrese la cantidad de la venta 4 : ");
	v4=sc.nextDouble();
	vf=v1+v2+v3+v4;
	if (vf<=1000000)
		com=vf*0.02;
	else if (vf < 15000000)
		com=vf*0.04;
	else
		com=vf*0.10;
	System.out.println("El total de ventas del mes es de : $"+vf);
	System.out.println("La comision ganada es de : $"+com);
	}
}
	