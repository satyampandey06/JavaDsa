package Strings;

public class reverseEachWord {
    public static void main(String[] args) {
        String str = "Java is powerful";

        String result = "";
        String word = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                word += ch;
            } else {
                // Reverse the current word
                for (int j = word.length() - 1; j >= 0; j--) {
                    result += word.charAt(j);
                }
                result += " ";
                word = "";
            }
        }
        // Reverse the last word
        for (int j = word.length() - 1; j >= 0; j--) {
            result += word.charAt(j);
        }
        System.out.println("Original String: " + str);
        System.out.println("Reversed Words: " + result);
    }

}
