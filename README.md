# Substitution Cipher

In this project you will write two functions, `encrypt` and `decrypt`, that
scramble and unscramble a message using a substitution cipher.

## How a substitution cipher works

Line up the normal alphabet against a scrambled one, the **cipher alphabet**:

```
plain:   a b c d e f g h i j k l m n o p q r s t u v w x y z
cipher:  q w e r t y u i o p a s d f g h j k l z x c v b n m
```

To encrypt, replace every letter with the letter beneath it. `a` becomes `q`,
`b` becomes `w`, and so on. To decrypt, go the other direction.

```
plain text:  hello world
encrypted:   itssg vgksr
```

Spaces, digits, and punctuation are left alone.

## Your task

Open `Cipher.java`. Fill in:

1. `encrypt(String message, char[] cipherAlphabet)` returns the encrypted `String`.
2. `decrypt(String message, char[] cipherAlphabet)` returns the decrypted `String`.
3. `main`, which should:
   - read a line of text from the user with a `Scanner`
   - build the cipher alphabet as a `char[]` of 26 letters
   - encrypt the text and print it
   - decrypt the encrypted text and print it (it should match the original)

## Rules

- **No global variables.** Nothing is declared outside a method. The cipher
  alphabet is created in `main` and *passed* to your functions. Results come
  back through `return`.
- `encrypt` and `decrypt` do not use `Scanner` and do not print.
  Only `main` does input and output.
- Characters that are not lowercase letters are copied through unchanged.

## Hints

- A `char` can be used like a number: `'c' - 'a'` is `2`. This lets you turn a
  letter into an array index.
- Going the other direction, `(char) ('a' + 2)` is `'c'`.
- For decrypting, you need to *search* the cipher alphabet for a letter to find
  its index. A small helper method for this is a good idea.
- Build the result one character at a time (`String` concatenation or
  `StringBuilder`).

## Test it

Use the sample alphabet above and check these:

| Input         | Encrypted     |
|---------------|---------------|
| `hello world` | `itssg vgksr` |
| `abc xyz`     | `qwe bnm`     |
| `a-b, c!`     | `q-w, e!`     |

Then try your own alphabet. Any arrangement of all 26 letters (each used
exactly once) is a valid cipher. Decrypting an encrypted message should always
give back the original.

## Extensions (optional)

- Preserve uppercase letters.
- Generate a random cipher alphabet (shuffle the array).
- Let the user type in their own cipher alphabet and check that it contains
  all 26 letters exactly once.
- Write a method that, given a cipher alphabet, returns its inverse alphabet.
  Then `decrypt` can be just `encrypt` with the inverse.
