package Strings;

public class ReverseWordOrder {
    public static void main(String[] args) {
        String str = "Java is powerful";

        String result = "";
        String word = "";

        for (int i = str.length() - 1; i >= 0; i--) {

            char ch = str.charAt(i);

            if (ch != ' ') {
                word = ch + word;
            } else {

                if (!word.isEmpty()) {
                    if (!result.isEmpty()) {
                        result += " ";
                    }

                    result += word;
                    word = "";
                }
            }
        }

        // Add the first word
        if (!word.isEmpty()) {
            if (!result.isEmpty()) {
                result += " ";
            }

            result += word;
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed Word Order: " + result);
    }
}
