package classwork;
import java.util.Scanner;
public class numberppr {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int even,odd,n,pos,neg,zero;
		even = odd = pos = neg = zero =0 ;
		System.out.println("Enter a number:");
		n = sc.nextInt();
		if(n%2==0) {
			System.out.println("the number " +n + " is even" );
		}
		else {
			System.out.println("the number " +n + " 	is odd");
		}
		
		if(n>0) {
			System.out.println("the number is positive");
		}
		else if(n<0) {
			System.out.println("the number is negative");
		}
		else {
			System.out.println("the number is zero ");
		}
		

	}

}
