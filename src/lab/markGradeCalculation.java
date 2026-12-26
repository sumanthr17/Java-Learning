package lab;

import java.util.Scanner;

public class markGradeCalculation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int sub1,sub2,sub3,sub4,sub5,per;
		System.out.println("enter the marks of the 5 subjects(100/sub):");
		sub1 = sc.nextInt();
		sub2 = sc.nextInt();
		sub3 = sc.nextInt();
		sub4 = sc.nextInt();
		sub5 = sc.nextInt();
		
		per = (sub1+sub2+sub3+sub4+sub5)/5;  // marking per sub 100
		
		if(per>=90) {
			System.out.println("Grade A");
		}
		else if(per>=80 && per<90) {
			System.out.println("Grade B");
		}
		else if(per>=70 && per<80) {
			System.out.println("Grade C");
		}
		else if(per>=60 && per< 70) {
			System.out.println("Grade D");
		}
		else if(per>=50 && per< 60) {
			System.out.println("Grade E");
		}
		else {
			System.out.println("Fail");
		}
		
		sc.close();
	}
}
