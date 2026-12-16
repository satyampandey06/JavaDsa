package Strings;

import java.util.Scanner;

public class isRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 String: ");
        String str1 = sc.nextLine();
        System.out.println("Enter 2 String: ");
        String str2 = sc.nextLine();
        int L1 = str1.length();
        int L2 = str2.length();

        boolean isRotation = false;
        int rotation = 0;

        if (L1 == L2) {

            if (L1 == 0) {
                isRotation = true;
            }

            for (int i = 1; i <= L1; i++) {

                String rotated = "";

                // Last i characters move to the front
                for (int j = L1 - i; j < L1; j++) {
                    rotated += str1.charAt(j);
                }

                // Remaining characters move to the back
                for (int j = 0; j < L1 - i; j++) {
                    rotated += str1.charAt(j);
                }

                if (rotated.equals(str2)) {
                    isRotation = true;
                    rotation = i;
                    break;
                }
            }
        }

        if (!isRotation) {
            System.out.println("Not rotation");
        } else {
            System.out.println("Rotation and right rotate first string " + rotation + " times.");
        }

        sc.close();
    }
}
