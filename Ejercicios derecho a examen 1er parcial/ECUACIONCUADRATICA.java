import java.util.Scanner;
public class ECUACIONCUADRATICA{
	public static void main(String []args){
	Scanner sc= new Scanner(System.in);
	double a,b,c,discriminante,d,e;
	System.out.println("--Ingrese el valor de A :");
	a =sc.nextDouble();
	System.out.println("--Ingrese el valor de B :");
	b= sc.nextDouble();
	System.out.println("--Ingrese el valor de C :");
	c =sc.nextDouble();
	if (a==0){
	System.out.println("Ecuacion no cuadratica debido al valor de a=0");
	return;
	}
	discriminante=b*b-4*a*c;
	if (discriminante<0){
	System.out.println("ERROR DE RAICES");
	} else {
	d=(-b + Math.sqrt(discriminante))/(2*a);
	e=(-b - Math.sqrt(discriminante))/(2*a);
	System.out.println("Las raices son:");
	System.out.println("x1 = "+d);
	System.out.println("x2 = "+e);
	}
	}
}
	