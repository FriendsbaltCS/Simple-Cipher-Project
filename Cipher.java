import java.util.Scanner;

/**
 * Substitution Cipher Project
 *
 * A substitution cipher replaces each letter of the alphabet with a different
 * letter, according to a "cipher alphabet." This program encrypts and decrypts
 * messages using one.
 *
 * RULES:
 *   - Do NOT declare any variables outside of a method (no globals).
 *     All data must travel through parameters and return values.
 *   - Your methods must not read from the Scanner or print anything.
 *     Only main() does input and output.
 */
public class Cipher {

    /**
     * Encrypts a message using a cipher alphabet.
     *
     * For each lowercase letter in the message, find its position in the plain
     * alphabet (a = 0, b = 1, ...) and replace it with the letter at that same
     * position in cipherAlphabet. Any character that is not a lowercase letter
     * (spaces, digits, punctuation) is kept as-is.
     *
     * @param message        the plain text to encrypt
     * @param cipherAlphabet an array of 26 chars; cipherAlphabet[0] is what 'a'
     *                       becomes, cipherAlphabet[1] is what 'b' becomes, etc.
     * @return the encrypted message
     */
    public static String encrypt(String message, char[] cipherAlphabet) {
        // TODO: write this method
        return "";
    }

    /**
     * Decrypts a message that was encrypted with the given cipher alphabet.
     *
     * For each character in the message that appears in cipherAlphabet, find its
     * position there and replace it with the plain letter at that position
     * ('a' + position). Any other character is kept as-is.
     *
     * @param message        the encrypted text
     * @param cipherAlphabet the same array that was used to encrypt
     * @return the original plain text
     */
    public static String decrypt(String message, char[] cipherAlphabet) {
        // TODO: write this method
        return "";
    }

    // You may add helper methods here if you want them.
    // (Hint: a method that finds the index of a char in a char[] might be handy.)

    public static void main(String[] args) {
        // TODO:
        //   1. Create a Scanner and read a line of text from the user.
        //   2. Create the cipher alphabet array (see README for a sample).
        //   3. Call encrypt and print the result.
        //   4. Call decrypt on the encrypted text and print the result.
        //      It should match what the user typed in.
    }
}
