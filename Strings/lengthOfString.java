package Strings;

import java.util.Scanner;

public class lengthOfString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your String: ");
        String s = sc.nextLine();
        
        System.out.println("Length of siting is: "+s.length());
        int count = 0;
        try{
            for(int i=0; ; i++){
                s.charAt(i);
                count++;
            }
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("length of string is: "+count);
        }
        

        
        
        sc.close();
    }
}
