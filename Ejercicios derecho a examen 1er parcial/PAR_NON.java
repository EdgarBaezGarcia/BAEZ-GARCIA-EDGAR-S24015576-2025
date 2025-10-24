import java.util.Scanner;
public class PAR_NON{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	int n;
	System.out.println("--Ingrese su numero--");
	n=sc.nextInt();
	if (n% 2==0)
		System.out.println("--El numero ingresado es PAR");
	else
		System.out.println("--El numero ingresado es NON");
	}
}
