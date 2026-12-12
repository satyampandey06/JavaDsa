package Strings;

import java.util.Scanner;

public class lengthOfString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your String: ");
        String s = sc.nextLine();
        
        System.out.println("Length of siting is: "+s.length());
        
        sc.close();
    }
}
