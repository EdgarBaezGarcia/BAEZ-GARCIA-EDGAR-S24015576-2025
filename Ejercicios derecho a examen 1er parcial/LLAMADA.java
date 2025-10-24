import java.util.Scanner;
public class LLAMADA{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	int min;
	double total;
	System.out.println("--Ingrese la duracion de su llamada en minutos--");
	min=sc.nextInt();
	if (min <=3){
		total=10;
	}else{
		total=10+(min-3);
	}
	System.out.println("--Lo que debes pagar en total es :$"+ total);
	}
}