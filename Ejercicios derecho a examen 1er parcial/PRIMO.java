import java.util.Scanner;
public class PRIMO{
	public static void main(String [] args){
	Scanner sc=new Scanner(System.in);
	int n;
	System.out.println("--Ingresa un número: ");
	n=sc.nextInt();
	if(n<=1){
		System.out.println(+n + " no es un numero primo");
	}
	else if (n==2 || n==3 || n==5 || n==7){
		System.out.println(+ n + " es un numero primo");
	}
	else if (n%2==0 || n%3==0 || n%5==0 || n%7==0){
		System.out.println(+ n + " no es un numero primo");
	}
	else {
	System.out.println(+ n +" es un numero primo");
	}
	}
}
	
		
	
	
	
