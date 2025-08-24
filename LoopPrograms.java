package loopprograms;

import java.util.Scanner;

public class LoopPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number for factorial: ");
        int num = sc.nextInt();
        System.out.println("Factorial: " + factorial(num));

        System.out.print("Enter n for Fibonacci series: ");
        int n = sc.nextInt();
        fibonacci(n);

        System.out.print("\nEnter a number to reverse: ");
        int revNum = sc.nextInt();
        System.out.println("Reversed: " + reverseNumber(revNum));

        System.out.print("\nEnter a number to find sum of digits: ");
        int sumNum = sc.nextInt();
        System.out.println("Sum of digits: " + sumOfDigits(sumNum));

        System.out.println("\nPrime numbers between 1 and 100:");
        printPrimes();
    }

    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print("Fibonacci: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int sum = a + b;
            a = b;
            b = sum;
        }
        System.out.println();
    }

    static int reverseNumber(int num) {
        int reverse = 0;
        while (num != 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        return reverse;
    }

    static int sumOfDigits(int num) {
        int sum = 0;
        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    static void printPrimes() {
        for (int i = 2; i <= 100; i++) {
            boolean isPrime = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime)
                System.out.print(i + " ");
        }
        System.out.println();
    }
}