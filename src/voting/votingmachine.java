package voting;

import java.util.Scanner;

public class votingmachine {

	public static void main(String[]args) {
		Scanner src = new Scanner(System.in);
		int ch;
		do {
			partydetails();
			ch = Integer.parseInt(src.next());
			switch(ch) {
			case 1:
				party1();
					break;
			case 2:
				party2();
				break;
			case 3:
				party3();
				break;
			case 4:
				party4();
				break;
			case 5:
				System.exit(0);
			}
		}while(ch>0);
		
	
	}

	private static void party4() {
		System.out.println("You voted NDK");
		
	}

	private static void party3() {
		System.out.println("You voted JSP");
		
	}

	private static void party2() {
		System.out.println("You voted TDP");
		
	}

	private static void party1() {
		System.out.println("You voted YCP");
		
	}

	private static void partydetails() {
		System.out.println("Choose party to vote");
		System.out.println("\t1.YCP");
		System.out.println("\t2.TDP");
		System.out.println("\t3.JSP");
		System.out.println("\t4.NDK");
		System.out.println("\t5.exit");
		
	}
	
}
