import java.util.Scanner;

public class PasswordStrengthChecker {

    // To check what is missing in the password using ASCII values
    public static void checkPassword(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            int ascii = (int) password.charAt(i);

            if (ascii >= 65 && ascii <= 90) {
                // 65-90 = A to Z
                hasUpper = true;
            } else if (ascii >= 97 && ascii <= 122) {
                // 97-122 = a to z
                hasLower = true;
            } else if (ascii >= 48 && ascii <= 57) {
                // 48-57 = 0 to 9
                hasNumber = true;
            } else {
                // rest all are special characters
                hasSpecial = true;
            }
        }

        int missingCount = 0;

        if (password.length() < 8) {
            System.out.println(" - At least 8 characters needed");
            missingCount++;
        }
        if (hasUpper == false) {
            System.out.println(" - Add one uppercase letter (A-Z)");
            missingCount++;
        }
        if (hasLower == false) {
            System.out.println(" - Add one lowercase letter (a-z)");
            missingCount++;
        }
        if (hasNumber == false) {
            System.out.println(" - Add one number (0-9)");
            missingCount++;
        }
        if (hasSpecial == false) {
            System.out.println(" - Add one special character like @ # $ !");
            missingCount++;
        }

        // To show the strength
        System.out.println();
        if (missingCount == 0) {
            System.out.println("Password strength: Strong");
            System.out.println("Great! Your password meets all the criteria.");
        } else if (missingCount <= 2) {
            System.out.println("Password strength: Medium");
            System.out.println("Add the above things to make it stronger.");
        } else {
            System.out.println("Password strength: Weak");
            System.out.println("This password is too weak, add the above things.");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = input.nextLine();

        checkPassword(password);

        input.close();
    }
}
