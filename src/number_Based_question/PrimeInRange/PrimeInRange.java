package number_Based_question.PrimeInRange;

import java.util.Scanner;

public class PrimeInRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the starting point of the range");
        int start = sc.nextInt();

        System.out.println("Enter the ending point of the range");
        int end = sc.nextInt();

        printPrimeInRange(start, end);

        sc.close();
    }

    public static void printPrimeInRange(int start, int end) {

        int count = 0;

        for(int i = start; i <= end; i++) {

            if(isPrime(i)) {

                System.out.print(" "+i);

                count++;
            }
        }

        System.out.print("\nTotal Prime Numbers are: " + count);
    }

    public static boolean isPrime(int i) {

        if(i <= 1)
            return false;

        for(int j = 2; j*j <= i; j++) {

            if(i % j == 0)
                return false;
        }

        return true;
    }
}