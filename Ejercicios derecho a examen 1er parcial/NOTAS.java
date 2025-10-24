import java.util.Scanner;
public class NOTAS{
	public static void main(String [] args){
	Scanner sc= new Scanner (System.in);
	double nota;
	String valoracion="";
	System.out.println("--Ingresa tu calificacion (0.0 a 5.0)--");
	nota = sc.nextDouble();
	if (nota >=0.0 && nota <= 1.0)
		valoracion="Pesima";
	else if (nota >=1.1 && nota <= 2.0)
		valoracion="Mala";
	else if (nota >=2.1 && nota <= 2.9)
		valoracion="Regular";
	else if (nota >=3.0 && nota <= 4.0)
		valoracion="Buena";
	else if (nota >=4.1 && nota <= 5.0)
		valoracion="Exelente";
	else
		valoracion="_______Nota no valida______";

	System.out.println("La valoracion de tu nota es : "+valoracion);
	}
}	