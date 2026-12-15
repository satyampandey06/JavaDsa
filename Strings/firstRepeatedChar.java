package Strings;

import java.util.Scanner;

public class firstRepeatedChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();
        boolean found = false;
        outer:
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            for(int j=i+1; j<str.length(); j++){
                if(ch == str.charAt(j)){
                    System.out.println("the first Repeated Char is: "+ch);
                    found = true;
                    break outer;
                }
            }
        }
        if(!found){
            System.out.println("No Repeated Char found.");
        }
        
        sc.close();
    }
}
