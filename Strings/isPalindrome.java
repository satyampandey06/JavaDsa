package Strings;

import java.util.Scanner;

public class isPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter word : ");
        String str = sc.nextLine();
        int end = str.length()-1;
        int isPalindrome = 0;
        for(int i=0; i<end; i++){
            char ch = str.charAt(i);
            char Ech = str.charAt(end);
            System.out.println(ch + " " + Ech);
            if(ch == Ech){
                isPalindrome = 1;
                end--;
            }
            else{
                isPalindrome = 0;
                break;
            }

            if(i==end){
                break;
            }
        }
        if(isPalindrome ==1){
            System.out.println("Palindrome.");
        }
        else{
            System.out.println("Not a Palindrome.");
        }
        sc.close();
    }
}
