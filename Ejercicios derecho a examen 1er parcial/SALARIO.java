import java.util.Scanner;
public class SALARIO{
	public static void main(String [] args){
	Scanner sc= new Scanner(System.in);
	Double salario1,aumento,salario2;
	System.out.println("--Ingrese el salario del trabajador:");
	salario1=sc.nextDouble();
	aumento=salario1*0.25;
	salario2=salario1+aumento;
	System.out.println("--El nuevo salario con aumento del 25% es de :$"+salario2);
	}
}
	