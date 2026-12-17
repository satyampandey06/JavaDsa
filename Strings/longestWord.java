package Strings;

import java.util.Scanner;

public class longestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter some words: ");
        String str = sc.nextLine();

        String longestWord = "";
        String currentWord = "";
        int maxLength = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch != ' ') {
                currentWord += ch;
            } 
            else {

                if (currentWord.length() > maxLength) {
                    maxLength = currentWord.length();
                    longestWord = currentWord;
                }

                currentWord = "";
            }
        }
        // Check the last word
        if (currentWord.length() > maxLength) {
            maxLength = currentWord.length();
            longestWord = currentWord;
        }
        System.out.println("Longest Word: " + longestWord);
        System.out.println("Length: " + maxLength);
        sc.close();
    }
}
