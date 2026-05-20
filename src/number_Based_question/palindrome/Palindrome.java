package number_Based_question.palindrome;

import java.util.Scanner;

public class Palindrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number:");

        int n = sc.nextInt();

        printPalindrome(n);

        sc.close();
    }

    public static void printPalindrome(int n) {

        int original = n;

        int reverse = 0;

        while (n != 0) {

            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        System.out.println("Original Number : " + original);

        System.out.println("Reverse Number : " + reverse);

        if (original == reverse) {

            System.out.println("Palindrome Number");

        } else {

            System.out.println("Not Palindrome Number");
        }
    }
}