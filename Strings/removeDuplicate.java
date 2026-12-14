package Strings;

import java.util.Scanner;

public class removeDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();
        
        String s = "";
    
        for(int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            boolean found = false;
            for(int j=0; j<i; j++){
                char match = str.charAt(j);
                if(ch == match){
                    found = true;
                    break;
                } 
            }
            if(!found){
                s += ch;
            }
        }
        System.out.println(s);
        sc.close();
    }
}
