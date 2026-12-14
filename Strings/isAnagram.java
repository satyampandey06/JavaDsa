package Strings;

import java.util.Scanner;
// anagram = same letter but position differnt .
public class isAnagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter String: ");
        String str1 = sc.nextLine();
        System.out.println("Enter string to check Anagram: ");
        String str2 = sc.nextLine();
        boolean isAnagram = true;
        if(str1.length() != str2.length()){
            isAnagram = false;
        }
        else{
            for(int i=0; i<str1.length(); i++){
                char ch = str1.charAt(i);
                int count1 = 0;
                int count2 = 0;
                for(int j=0; j<str1.length(); j++){
                    if(ch == str1.charAt(j)){
                        count1++;
                    }
                }
                for(int j=0; j<str2.length(); j++){
                    if(ch == str2.charAt(j)){
                        count2++;
                    }
                }
                if(count1 != count2){
                    isAnagram = false;
                }
            }
        }
        if(isAnagram){
            System.out.println("it is Anagram");
        }
        else{
            System.out.println("Not Anagram");
        }
        sc.close();
    }
}
