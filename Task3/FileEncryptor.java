import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FileEncryptor {

    // To shift every character by the key value
    public static String shiftText(String text, int key) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            int ascii = (int) ch;
            int newAscii = ascii + key;
            result = result + (char) newAscii;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Do you want to Encrypt or Decrypt? (e/d): ");
        String choice = input.nextLine().trim().toLowerCase();

        if (choice.equals("e") == false && choice.equals("d") == false) {
            System.out.println("Please choose e or d only.");
            input.close();
            return;
        }

        System.out.print("Enter file name or path: ");
        String filePath = input.nextLine().trim();

        System.out.print("Enter key (a small number, like 3): ");
        String keyTyped = input.nextLine().trim();

        int key;
        try {
            key = Integer.parseInt(keyTyped);
        } catch (Exception e) {
            System.out.println("Key must be a number.");
            input.close();
            return;
        }

        try {
            String fileData = Files.readString(Path.of(filePath));

            String finalData;
            String outputPath;

            if (choice.equals("e")) {
                finalData = shiftText(fileData, key);
                outputPath = filePath + ".enc";
                System.out.println("File Encrypted Successfully!");
            } else {
                finalData = shiftText(fileData, -key);
                outputPath = filePath + ".dec";
                System.out.println("File Decrypted Successfully!");
            }

            Files.writeString(Path.of(outputPath), finalData);
            System.out.println("Saved to: " + outputPath);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        input.close();
    }
}
