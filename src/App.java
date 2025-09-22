import java.util.Scanner;

public class App {

    private static int charToNum(char c) {
        return Character.toUpperCase(c) - 'A';
    }

    private static char numToChar(int n) {
        return (char) (n + 'A');
    }

    private static boolean isNumeric(String key) {
        return key.matches("\\d+");
    }

    public static String encrypt(String plaintext, String key) {
        plaintext = plaintext.toUpperCase().replaceAll("[^A-Z]", "");
        StringBuilder fullkey = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append(numToChar(k));
        } else {
            fullkey.append(key.toUpperCase());
        }
        while (fullkey.length() < plaintext.length()) {
            fullkey.append(plaintext.charAt(fullkey.length() - (isNumeric(key) ? 1 : key.length())));
        }
        StringBuilder ciphertext = new StringBuilder();
        for (int i = 0; i < plaintext.length(); i++) {
            int p = charToNum(plaintext.charAt(i));
            int k = charToNum(fullkey.charAt(i));
            int c = (p + k) % 26;
            ciphertext.append(numToChar(c));
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, String key) {
        ciphertext = ciphertext.toUpperCase().replaceAll("[^A-Z]", "");
        StringBuilder plaintext = new StringBuilder();
        StringBuilder fullkey = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append(numToChar(k));
        } else {
            fullkey.append(key.toUpperCase());
        }
        for (int i = 0; i < ciphertext.length(); i++) {
            int c = charToNum(ciphertext.charAt(i));
            int k = charToNum(fullkey.charAt(i));
            int p = (c - k + 26) % 26;
            char plainchar = numToChar(p);
            plaintext.append(plainchar);
            fullkey.append(plainchar);
        }
        return plaintext.toString();
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("Enter a plaintext: ");
            String p = sc.nextLine();
            System.out.print("Enter a key: ");
            String k = sc.nextLine();

            String e = encrypt(p, k);
            System.out.println("Encrypt: "+e);
            
            String d = decrypt(e, k);
            System.out.println("Decrypt: " + d);

            System.out.println("Do you want to try again (yes/no): ");
            String ans = sc.nextLine();
            if (!ans.equals("yes")) {
                System.out.println("Exiting...");
                break;

            }

        }

    }

}
