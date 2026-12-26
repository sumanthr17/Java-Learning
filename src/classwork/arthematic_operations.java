package classwork;
import java.util.*;

public class arthematic_operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int x,y;
		System.out.println("enter any two numbers:");
		x = sc.nextInt();
		y = sc.nextInt();
		System.out.println("addition:"+(x+y));
		System.out .println("subraction:"+(x-y));
		System.out .println("multiply:"+(x*y));
		System.out .println("division:"+(x/y));
		
		sc.close();
	}

}
