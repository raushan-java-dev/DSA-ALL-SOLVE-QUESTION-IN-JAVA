package numbers_based_Question.reverse;

import java.util.Scanner;

public class Reverse {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n = sc.nextInt();
		printReverse(n);
		sc.close();
	}

	public static void printReverse(int n) {
		System.out.println("Original Number :" + n);
		int reverse = 0;

		while (n != 0) {
			int digit = n % 10;
			reverse = reverse * 10 + digit;
			n = n / 10;
		}
		System.out.println("Reverse Number :" + reverse);

	}

}
