package Strings;

import java.util.Scanner;

public class mostAppearedChar{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();
        char maxAppeared = '\0';
        int maxCount =0;
        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            int count =0;
            for(int j=0; j<str.length(); j++){
                if(ch == str.charAt(j)){
                    count++;
                }
            }
            if(count>maxCount){
                maxCount = count;
                maxAppeared = ch;
            }
        }
        if(maxCount ==1){
            System.out.println("No maximum apeared Char. all apeared once.");
        }
        else{
            System.out.println("maximum Appeared Char is : "+ maxAppeared+ " "+maxCount+ " times appeared.");
        }
        sc.close();
    }
}