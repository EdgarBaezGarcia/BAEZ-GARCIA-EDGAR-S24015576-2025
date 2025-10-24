import java.util.Scanner;
public class PRESUPUESTOH{
	public static void main(String [] args){
	Scanner sc= new Scanner(System.in);
	double pre,gine,trauma,pedia;
	System.out.println("--Ingrese el presupuesto total: ");
	pre=sc.nextDouble();
	gine=pre*0.40;
	trauma=pre*0.30;
	pedia=pre*0.30;
	System.out.println("--Ginecolgia recibe un total del presupuesto de: $"+gine);
	System.out.println("--Traumatolgoia recibe un total del presupuesto de : $"+trauma);
	System.out.println("--Pediatria recibe un total del presupuesto de : $"+pedia);
	}
}
	