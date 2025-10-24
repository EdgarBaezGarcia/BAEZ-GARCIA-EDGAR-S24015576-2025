import java.util.Scanner;
public class PAGOEMEPLEADO{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	double horas,sueldo,sueldosalud=0,sub=0,sueldosub=0,sueldototal,dessalud;
	int categoria=0;
	System.out.println("--Cuantas horas trabajaste?:");
	horas =sc.nextDouble();
	if (horas<=0 || horas>744){
	System.out.println("cantidad de horas invalida");
	return;
	}
	System.out.println("--Cuanto ganas por hora? :");
	sueldo=sc.nextDouble();
	switch((int)sueldo){
	case 20000:
		categoria=1;
		break;
	case 15000:
		categoria=2;
		break;
	case 10000:
		categoria=3;
		break;
	case 7500:
		categoria=4;
		break;
	default:
		System.out.println("Ese no es un sueldo que asigna la organización");
	return;
	}
		
	sueldototal=sueldo*horas;
	dessalud=sueldo*0.072;
	sueldosalud=sueldototal-dessalud;
		if(sueldototal<1000000){
		sub=sueldototal+0.15;
		}
		sueldosub=sueldosalud+sub;
	
	System.out.println("--PAGO FINAL--");
	System.out.println("Trabajaste un total de :"+horas+" horas.");
	System.out.println("Tu ganancia por hora es de "+sueldo+ " por lo tanto perteneces a la categoria :"+categoria);
	System.out.println("tu sueldo con decuento por salud es"+sueldosalud);
	System.out.println("tu spago final sera de "+ sueldosub);
	}
}

	
 








	