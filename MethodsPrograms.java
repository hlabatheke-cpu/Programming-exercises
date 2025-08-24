package methodsprograms;

import java.util.Scanner;

public class MethodsPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to check prime: ");
        int num = sc.nextInt();
        System.out.println("Is prime: " + isPrime(num));

        System.out.print("Enter a number for factorial: ");
        int factNum = sc.nextInt();
        System.out.println("Factorial: " + factorial(factNum));

        System.out.print("Enter two numbers for GCD: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("GCD: " + gcd(a, b));

        sc.nextLine();
        System.out.print("Enter a string to reverse: ");
        String str = sc.nextLine();
        System.out.println("Reversed string: " + reverseString(str));

        System.out.print("Enter a number to check palindrome: ");
        int palNum = sc.nextInt();
        System.out.println("Is palindrome: " + isNumberPalindrome(palNum));
    }

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static String reverseString(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    static boolean isNumberPalindrome(int num) {
        int original = num, reverse = 0;
        while (num != 0) {
            reverse = reverse * 10 + num % 10;
            num /= 10;
        }
        return original == reverse;
    }
}
