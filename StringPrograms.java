package stringprograms;

import java.util.Scanner;
import java.util.Arrays;

public class StringPrograms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Is palindrome: " + isPalindrome(str));
        System.out.println("Vowel count: " + countVowels(str));
        frequencyOfCharacters(str);

        System.out.print("\nEnter second string for anagram check: ");
        String str2 = sc.nextLine();
        System.out.println("Are anagrams: " + isAnagram(str, str2));

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        System.out.println("Longest word: " + findLongestWord(sentence));
    }

    static boolean isPalindrome(String str) {
        String rev = new StringBuilder(str).reverse().toString();
        return str.equalsIgnoreCase(rev);
    }

    static int countVowels(String str) {
        int count = 0;
        for (char c : str.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) != -1) count++;
        }
        return count;
    }

    static void frequencyOfCharacters(String str) {
        int[] freq = new int[256];
        for (char c : str.toCharArray()) {
            freq[c]++;
        }
        System.out.println("Character frequencies:");
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] != 0) System.out.println((char)i + " : " + freq[i]);
        }
    }

    static boolean isAnagram(String str1, String str2) {
        char[] arr1 = str1.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] arr2 = str2.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    static String findLongestWord(String sentence) {
        String[] words = sentence.split("\\s+");
        String longest = "";
        for (String word : words) {
            if (word.length() > longest.length()) longest = word;
        }
        return longest;
    }
}