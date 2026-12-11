package Strings;
import java.util.Scanner;
public class Basic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. String Declaration and Initialization
        String str = "Satyam";

        System.out.println("Original String: " + str);

        // 2. Creating String using new keyword
        String str2 = new String("Pandey");

        System.out.println("Second String: " + str2);

        // 3. Finding String Length
        System.out.println("Length: " + str.length());

        // 4. Accessing Characters using charAt()
        System.out.println("Character at index 0: " + str.charAt(0));
        System.out.println("Character at index 3: " + str.charAt(3));

        // 5. Accessing all characters using loop
        System.out.println("\nAll Characters:");

        for (int i = 0; i < str.length(); i++) {
            System.out.println("Index " + i + " = " + str.charAt(i));
        }

        // 6. Converting to Uppercase
        System.out.println("\nUppercase: " + str.toUpperCase());

        // 7. Converting to Lowercase
        System.out.println("Lowercase: " + str.toLowerCase());

        // 8. Comparing Strings using equals()
        String a = "Java";
        String b = "Java";

        System.out.println("\nString Comparison: " + a.equals(b));

        // 9. String Immutability
        String message = "Hello";

        message.concat(" World");

        System.out.println("\nWithout Reassignment: " + message);

        message = message.concat(" World");

        System.out.println("With Reassignment: " + message);

        // 10. Taking String Input
        System.out.print("\nEnter your name: ");
        String name = sc.nextLine();

        System.out.println("Your Name: " + name);

        sc.close();
    }
}
