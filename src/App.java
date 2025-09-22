import java.util.Scanner;

public class App {

    private static int charToNum(char c) {
        return Character.toUpperCase(c) - 'A';
    }

    private static char numToChar(int n, boolean isLower) {
        return (char) (n + (isLower ? 'a' : 'A'));
    }

    private static boolean isNumeric(String key) {
        return key.matches("\\d+");
    }

    public static String encrypt(String plaintext, String key) {
        
        StringBuilder fullkey = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append((char) (k+'A'));
        } else {
            fullkey.append(key.toUpperCase());
        }
        while (fullkey.length() < plaintext.replaceAll("[^a-zA-Z]", "").length()) {
            fullkey.append(plaintext.replaceAll("[^a-zA-Z]", "").charAt(fullkey.length() - (isNumeric(key) ? 1 : key.length())));
        }
        StringBuilder ciphertext = new StringBuilder();
        int keyIndex = 0;
        for (int i = 0; i < plaintext.length(); i++) {

            char ch = plaintext.charAt(i);

            if (Character.isLetter(ch)) {
                boolean isLower = Character.isLowerCase(ch);

                int p = charToNum(ch);
                int k = charToNum(fullkey.charAt(keyIndex));
                int c = (p + k) % 26;

                ciphertext.append(numToChar(c, isLower));
                keyIndex++;
            } else {
                ciphertext.append(ch); 
            }
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, String key) {
       
        StringBuilder plaintext = new StringBuilder();
        StringBuilder fullkey = new StringBuilder();
        if (isNumeric(key)) {
            int k = Integer.parseInt(key) % 26;
            fullkey.append((char) (k + 'A'));
        } else {
            fullkey.append(key.toUpperCase());
        }
        int keyIndex = 0;
        for (int i = 0; i < ciphertext.length(); i++) {
            char ch = ciphertext.charAt(i);
             if (Character.isLetter(ch)) {
                boolean isLower = Character.isLowerCase(ch);

                int c = charToNum(ch);
                int k = charToNum(fullkey.charAt(keyIndex));
                int p = (c - k + 26) % 26;

                char plainchar = numToChar(p, isLower);
                plaintext.append(plainchar);

                fullkey.append(Character.toUpperCase(plainchar));
                keyIndex++;
            } else {
                plaintext.append(ch);
            }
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
