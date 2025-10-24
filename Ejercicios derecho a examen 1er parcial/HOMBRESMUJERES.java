import java.util.Scanner;
public class HOMBRESMUJERES{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int h,m,total;
	double ph,pm;
	System.out.print("Ingresa el número de hombres: ");
	h = sc.nextInt();
	System.out.print("Ingresa el número de mujeres: ");
	m = sc.nextInt();
	total = h+m;
	ph= (h*100.0)/total;
	pm= (m*100.0)/total;
	System.out.println("Porcentaje de hombres: "+ph+"%");
	System.out.println("Porcentaje de mujeres: "+pm+"%");
}
}
