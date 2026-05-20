package number_Based_question.palindrome;

import java.util.Scanner;

public class Palindrome_Number_Using_Inbuild_Method {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");

        int n = sc.nextInt();

        printPalindromeNumber(n);

        sc.close();
    }

    public static void printPalindromeNumber(int n) {

        // Number → String
        String s = String.valueOf(n);

        // Create StringBuilder object
        StringBuilder sb = new StringBuilder(s);

        // Reverse the string
        sb.reverse();

        // Convert back to String
        String reverse = sb.toString();

        System.out.println("Reverse Number : " + reverse);

        // Compare original and reverse
        if(s.equals(reverse)) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not Palindrome Number");
        }
    }
}