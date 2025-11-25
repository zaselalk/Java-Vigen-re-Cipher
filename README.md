# Java Vigenère Cipher

A simple Java implementation of the Vigenère Cipher encryption algorithm.

## What is the Vigenère Cipher?

The Vigenère Cipher is a method of encrypting alphabetic text using a series of interwoven Caesar ciphers based on the letters of a keyword. It was invented by Blaise de Vigenère in the 16th century and is a polyalphabetic substitution cipher.

## Features

- **Encrypt** plain text using a keyword
- **Decrypt** cipher text back to plain text using the same keyword
- Preserves letter case (uppercase and lowercase)
- Non-alphabetic characters are preserved unchanged

## Usage

### Encrypt

```java
String encryptedText = Vigenere.encrypt("Hello World", "key");
// Returns: "Rijvs Uyvjn"
```

### Decrypt

```java
String decryptedText = Vigenere.decrypt(encryptedText, "key");
// Returns "Hello World"
```

### Example

```java
public class Main {
    public static void main(String[] args) {
        String plainText = "Hello World";
        String key = "secret";
        
        // Encrypt the text
        String encrypted = Vigenere.encrypt(plainText, key);
        System.out.println("Encrypted: " + encrypted);
        
        // Decrypt the text
        String decrypted = Vigenere.decrypt(encrypted, key);
        System.out.println("Decrypted: " + decrypted);
    }
}
```

## How It Works

1. The key is converted to lowercase
2. For each letter in the text:
   - The position of the letter (0-25) is calculated
   - The position of the corresponding key letter is added (for encryption) or subtracted (for decryption)
   - The result is wrapped around using modulo 26
3. Non-letter characters are passed through unchanged

## Requirements

- Java 8 or higher

## Running the Project

Compile and run the `Vigenere.java` file:

```bash
cd src
javac Vigenere.java
java Vigenere
```

This runs a built-in demo that encrypts and decrypts a test string to verify the cipher works correctly.
