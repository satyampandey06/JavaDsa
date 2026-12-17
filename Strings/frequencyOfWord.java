package Strings;

public class frequencyOfWord {
    public static void main(String[] args) {
        String str = "java is easy and java is powerful";
        String checked = "";

        for (int i = 0; i < str.length(); i++) {
            // Skip spaces
            if (str.charAt(i) == ' ') {
                continue;
            }

            // Extract current word
            String word = "";

            while (i < str.length() && str.charAt(i) != ' ') {
                word += str.charAt(i);
                i++;
            }

            // Check whether word was already counted
            if (checked.contains(" " + word + " ")) {
                continue;
            }

            checked += " " + word + " ";

            // Count occurrences
            int count = 0;
            String currentWord = "";

            for (int j = 0; j <= str.length(); j++) {

                if (j < str.length() && str.charAt(j) != ' ') {
                    currentWord += str.charAt(j);
                } else {
                    if (currentWord.equals(word)) {
                        count++;
                    }

                    currentWord = "";
                }
            }

            System.out.println(word + ": " + count);
        }
    }

}
