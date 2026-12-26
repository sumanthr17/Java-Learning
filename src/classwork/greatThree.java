package classwork;
import java.util.Scanner;
public class greatThree {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1,num2,num3;
		System.out.println("enter any three number to find the greates amoung three:");
		num1 = sc.nextInt();
		num2 = sc.nextInt();
		num3 = sc.nextInt();
		if(num1>num2 && num1>num3) {
			System.out.println("number "+num1+" is the biggest");
		}
		else {
			if(num2>num3 && num2>num1) {
				System.out.println("number "+num2+" is the biggest");
			}
			else {
				System.out.println("number "+num3+" is the biggest");
			}
		}
		
		
		
		
	}

}
