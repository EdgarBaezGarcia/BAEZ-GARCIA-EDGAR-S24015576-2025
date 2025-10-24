import java.util.Scanner;
public class BANCO{
	public static void main(String [] args){
	Scanner sc =new Scanner(System.in);
	Double cap,gan,total;
	System.out.println("--Ingrese el capital que va a invertir--");
	cap=sc.nextDouble();
	gan=cap*0.02;
	total=cap+gan;
	System.out.println("--Su ganancia des pues de un mes  con un incremento de 2% es:$"+total);
	}
}