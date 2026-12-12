package Strings;

import java.util.Scanner;

public class reverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string to be reverse: ");
        String str = sc.nextLine();
        String rev= "" ;
        for(int i=str.length()-1; i>-1; i--){
            rev += (str.charAt(i));

        }
        System.out.println("Reversed string :");
        System.out.println(rev);
        sc.close();
    }
}
