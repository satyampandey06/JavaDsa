package Strings;

import java.util.Scanner;

public class nonRepeatingChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String str = sc.nextLine();
        int n = str.length();
        int found =0;
        String checked = "";
        System.out.println("First Non Repeating Element is: ");
        outer:
        for (int i = 0; i < n; i++) {

            char ch = str.charAt(i);

            // Skip previously checked characters
            for (int k = 0; k < checked.length(); k++) {

                char match = checked.charAt(k);

                if (match == ch) {
                    continue outer;
                }
            }

            found = 0;

            // Check duplicate characters
            for (int j = i + 1; j < n; j++) {

                char check = str.charAt(j);

                if (ch == check) {
                    found = 1;
                    break;
                }
            }

            if (found == 0) {
                System.out.println(ch);
                found = 2;
                break;
            }

            checked += ch;
        }
        if (found != 2) {
            System.out.println("not found");
        }
        sc.close();
    }
}
