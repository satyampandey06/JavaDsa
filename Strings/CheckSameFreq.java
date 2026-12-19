package Strings;

public class CheckSameFreq {
    public static void main(String[] args) {
        String str1 = "Dormitory";
        String str2 = "Dirty room";

        boolean isAnagram = true;

        int count1 = 0;
        int count2 = 0;

        // Count non-space characters
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != ' ') {
                count1++;
            }
        }

        for (int i = 0; i < str2.length(); i++) {
            if (str2.charAt(i) != ' ') {
                count2++;
            }
        }

        // Compare character counts
        if (count1 != count2) {
            isAnagram = false;
        } else {

            for (int i = 0; i < str1.length(); i++) {

                char ch = Character.toLowerCase(str1.charAt(i));

                // Skip spaces
                if (ch == ' ') {
                    continue;
                }

                int freq1 = 0;
                int freq2 = 0;

                // Count in first String
                for (int j = 0; j < str1.length(); j++) {
                    char temp = Character.toLowerCase(str1.charAt(j));

                    if (ch == temp) {
                        freq1++;
                    }
                }

                // Count in second String
                for (int j = 0; j < str2.length(); j++) {
                    char temp = Character.toLowerCase(str2.charAt(j));

                    if (ch == temp) {
                        freq2++;
                    }
                }

                if (freq1 != freq2) {
                    isAnagram = false;
                    break;
                }
            }
        }

        if (isAnagram) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
    }
}
