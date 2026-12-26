package classwork;

import java.util.*;
public class userinp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int id;
		String name;
		float cgpa;
		
		System.out.println("Enter id:");
		id = sc.nextInt();

		sc.nextLine();
		System.out.println("Enter the name:");
		name = sc.nextLine();

		System.out.println("enter the cgpa: ");
		cgpa = sc.nextFloat();
;

		System.out.println(id);

		System.out.println(name);
		
		System.out.println(cgpa);
		
		
	}
	
}
