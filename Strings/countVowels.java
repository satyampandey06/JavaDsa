package Strings;

import java.util.Scanner;

public class countVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Full Name :");
        String name = sc.nextLine();
        int count =0;
        for(int i=0; i<name.length(); i++){
            char ch = Character.toLowerCase(name.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {

                count++;
            }
        }
        System.out.println("Vowels are of "+ count + " times.");
        sc.close();
    }
}
