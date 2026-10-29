import java.util.Scanner;

public class StringChCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: "); // Fixed "Enetr" typo
        String str = sc.nextLine();
        System.out.println("Original String: " + str);
        
        int upperCount = 0;
        int lowerCount = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i); // 1. Extract the actual character

            // 2. Use clean, readable built-in checks
            if (Character.isUpperCase(ch)) {
                upperCount++;
            } else if (Character.isLowerCase(ch)) {
                lowerCount++;
            }
            // Spaces, numbers, and punctuation are safely ignored now!
        }

        if (upperCount > lowerCount) {
            System.out.println(str.toUpperCase());
        } else {
            System.out.println(str.toLowerCase());
        }

        sc.close();
    }
}
