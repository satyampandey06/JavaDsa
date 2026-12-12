package Strings;

import java.util.Scanner;

public class printChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("String enter Karo Baba: ");
        String str = sc.nextLine();
        for(int i=0; i<str.length(); i++){
            System.out.println("At Index "+i+" Char is: "+str.charAt(i));
        }
        sc.close();
    }
}
