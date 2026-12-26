package classwork;

import java.util.Scanner;

public class voteElgilabe {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		System.out.println("enter your age");
	    age = sc.nextInt();;
	    if(age>=18) {
	    	System.out.println("you are elgiable");
	    }
	    else {
	    	System.out.println("you are not elgiable");
	    }
		sc.close();
	}

}
