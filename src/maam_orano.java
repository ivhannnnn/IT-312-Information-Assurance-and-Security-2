import java.util.Scanner;

public class maam_orano {

    public static String encrypt(String plaintext, int key) {
        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < plaintext.length(); i++) {
            char ch = plaintext.charAt(i);
            if (Character.isLowerCase(ch)) {
                ch = (char) ((ch - 'a' + key) % 26 + 'a');
            } else if (Character.isUpperCase(ch)) {
                ch = (char) ((ch - 'A' + key) % 26 + 'A');
            }
            ciphertext.append(ch);
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, int key) {
        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < ciphertext.length(); i++) {
            char ch = ciphertext.charAt(i);
            if (Character.isLowerCase(ch)) {
                ch = (char) ((ch - 'a' - key + 26) % 26 + 'a');
            } else if (Character.isUpperCase(ch)) {
                ch = (char) ((ch - 'A' - key + 26) % 26 + 'A');
            }
            plaintext.append(ch);
        }
        return plaintext.toString();
    }

    public static String straightPBox(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    public static String expansionPBox(String input) {
        StringBuilder result = new StringBuilder();
        for (char ch : input.toCharArray()) {
            result.append(ch).append(ch);
        }
        return result.toString();
    }

    public static String compressionPBox(String input) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < input.length(); i += 2) {
            result.append(input.charAt(i));
        }
        return result.toString();
    }

    public static boolean isValidPlaintext(String text) {
        return text.matches("[a-zA-Z ]+"); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String plaintext;
        while (true) {
            System.out.print("Enter the plaintext (letters only): ");
            plaintext = scanner.nextLine();
            if (isValidPlaintext(plaintext)) {
                break;
            } else {
                System.out.println("Invalid input. Please enter letters and spaces only.");
            }
        }

        int key = -1;
        while (key < 0) {
            System.out.print("Enter the key (positive integer for shifting): ");
            if (scanner.hasNextInt()) {
                key = scanner.nextInt();
                if (key < 0) {
                    System.out.println("The key is invalid. Please enter a positive integer.");
                }
            } else {
                System.out.println("The key is invalid. Please enter a positive integer.");
                scanner.next(); 
            }
        }
        scanner.nextLine(); 

        
        String ciphertext = encrypt(plaintext, key);
        System.out.println("\nEncrypted ciphertext: " + ciphertext);

      
        System.out.println("\nChoose which P-Box to perform:");
        System.out.println("1. Straight P-Box");
        System.out.println("2. Expansion P-Box");
        System.out.println("3. Compression P-Box");
        System.out.print("Enter your choice (1/2/3): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

        String pboxResult = "";
        switch (choice) {
            case 1:
                pboxResult = straightPBox(ciphertext);
                System.out.println("Straight P-Box Output: " + pboxResult);
                break;
            case 2:
                pboxResult = expansionPBox(ciphertext);
                System.out.println("Expansion P-Box Output: " + pboxResult);
                break;
            case 3:
                pboxResult = compressionPBox(ciphertext);
                System.out.println("Compression P-Box Output: " + pboxResult);
                break;
            default:
                System.out.println("Invalid choice. No P-Box performed.");
        }

      
        String decryptChoice;
        do {
            System.out.print("\nWould you like to decrypt the ciphertext using the same key? (yes/no): ");
            decryptChoice = scanner.nextLine().trim().toLowerCase();

            if (decryptChoice.equals("yes")) {
                System.out.print("Enter the key to decrypt: ");
                int enteredKey = scanner.nextInt();
                scanner.nextLine();

                if (enteredKey == key) {
                    String decryptedText = decrypt(ciphertext, enteredKey);
                    System.out.println("Decrypted plaintext: " + decryptedText);
                } else {
                    System.out.println("Incorrect key. Decryption failed.");
                }

            } else if (!decryptChoice.equals("no")) {
                System.out.println("Invalid input, please type 'yes' or 'no'.");
            }

        } while (!decryptChoice.equals("no"));

        System.out.println("\nThank you for using the encryption/decryption program.");
        scanner.close();
    }
}