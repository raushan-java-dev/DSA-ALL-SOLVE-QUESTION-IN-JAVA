package numbers_based_Question.reverse;

import java.util.Scanner;

public class Reverse_Using_Inbuild_Method {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n = sc.nextInt();
		printReverse(n);
		sc.close();
	}

	public static void printReverse(int n) {
		System.out.println("Original Number "+n);

		String reverse = new StringBuilder(String.valueOf(n)).reverse().toString();

		System.out.println("Reverse Number "+reverse);

	}
}
