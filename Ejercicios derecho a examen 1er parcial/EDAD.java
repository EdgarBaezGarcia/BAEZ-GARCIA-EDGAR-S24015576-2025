import java.util.Scanner;
public class EDAD{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	int nac,actual,edad;
	System.out.println("--Ingresa tu año de nacimiento: ");
	nac=sc.nextInt();
	System.out.println("--Ingresa el año actual: ");
	actual=sc.nextInt();
	edad=actual-nac;
	System.out.println("--Tu edad es: "+ edad +" años");
	}
}
