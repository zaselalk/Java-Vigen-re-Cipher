public class Vigenere {
    public static void main(String[] args) {
        String text = encrypt("qwertyuiopasdfghjklzxcvbnmQWERTYUIOPASDFGHJKLZXCVBNM", "zbc");
        System.out.println(text);
        System.out.println(decrypt(text, "zbc"));

    }

    public static String encrypt(String text, String key) {
        StringBuilder s = new StringBuilder();
        key = key.toLowerCase();

        int i = 0;
        for (char c : text.toCharArray()) {
            if (!Character.isLetter(c)) {
                s.append(c);
                continue;
            }
            char base = Character.isUpperCase(c) ? 'A' : 'a';

            int chPosition = c - base;
            int keyItemPosition = key.charAt(i % key.length()) - 'a';
            int encryptedPosition = (chPosition + keyItemPosition ) % 26  ;

            char encryptedChar = (char) (encryptedPosition + base);
            s.append(encryptedChar);
            i++;
        }

        return s.toString();
    }

    public static String decrypt(String text, String key) {
        StringBuilder s = new StringBuilder();
        key = key.toLowerCase();

        int i = 0;
        for (char c : text.toCharArray()) {
            if (!Character.isLetter(c)) {
                s.append(c);
                continue;
            }
            char base = Character.isUpperCase(c) ? 'A' : 'a';

            int chPosition = c - base;
            int keyItemPosition = key.charAt(i % key.length()) - 'a';
            int encryptedPosition = ((chPosition - keyItemPosition) +26 ) % 26  ;

            char encryptedChar = (char) (encryptedPosition + base);
            s.append(encryptedChar);
            i++;
        }

        return s.toString();
    }


}
