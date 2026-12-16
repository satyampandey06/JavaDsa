package Strings;

import java.util.Scanner;

public class lastRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String : ");
        String str = sc.nextLine();
        boolean found = false;
        char lastRepeating = '\0';
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            for(int j=i+1; j<str.length(); j++){
                if(ch == str.charAt(j)){
                    lastRepeating = ch;
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("No Repeating Char");
        }
        else{
            System.out.println("last repeating char is: "+lastRepeating);
        }
        sc.close();
    }
}
