import java.util.Scanner;

/**
 * SCANNER VALIDATION USING hasNext...() METHODS
 *
 * This version demonstrates Scanner's built-in validation methods:
 * hasNextByte(), hasNextShort(), hasNextInt(), hasNextLong(),
 * hasNextFloat(), hasNextDouble() and hasNextBoolean().
 *
 * Each hasNext...() method checks the next input token WITHOUT consuming it.
 * If the token is valid, the matching next...() method reads the value.
 * If it is invalid, next() consumes the bad token so the user can try again.
 *
 * Save as: ScannerHasNextValidation.java
 */
public class ScannerHasNextValidation {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   SCANNER INPUT VALIDATION USING hasNext()");
        System.out.println("==============================================\n");

        // Accepts values from -128 to 127.
        byte byteValue = readByte("Enter byte (-128 to 127): ");

        // Accepts values from -32768 to 32767.
        short shortValue = readShort("Enter short (-32768 to 32767): ");

        // Accepts a valid whole number within the int range.
        int intValue = readInt("Enter an integer: ");

        // Accepts a valid whole number within the long range.
        long longValue = readLong("Enter a long integer: ");

        // Accepts a valid float value.
        float floatValue = readFloat("Enter a float value: ");

        // Accepts a valid double value.
        double doubleValue = readDouble("Enter a double value: ");

        // Scanner does not have hasNextChar().
        // We read a token and check that it contains exactly one character.
        char charValue = readChar("Enter exactly one character: ");

        // hasNextBoolean() accepts only true or false.
        boolean booleanValue = readBoolean("Enter true or false: ");

        /*
         * nextBoolean() leaves the line separator after the token.
         * Consume the rest of that line before reading the full name.
         * Then nextLine() reads the complete name, including spaces.
         */
        sc.nextLine();
        String name = readString("Enter your full name: ");

        // Display all validated values.
        System.out.println("\n============== ACCEPTED INPUTS ==============");
        System.out.println("byte    : " + byteValue);
        System.out.println("short   : " + shortValue);
        System.out.println("int     : " + intValue);
        System.out.println("long    : " + longValue);
        System.out.println("float   : " + floatValue);
        System.out.println("double  : " + doubleValue);
        System.out.println("char    : " + charValue);
        System.out.println("boolean : " + booleanValue);
        System.out.println("String  : " + name);
        System.out.println("\nAll inputs are valid!");

        /*
         * This is a standalone program, so we close Scanner at the end.
         * Closing a Scanner connected to System.in also closes System.in.
         * In a larger application, do not close a shared System.in Scanner
         * while other parts of the application still need keyboard input.
         */
        sc.close();
    }

    // ------------------------------------------------------------
    // BYTE VALIDATION
    // ------------------------------------------------------------

    private static byte readByte(String message) {
        while (true) {
            System.out.print(message);

            // hasNextByte() checks whether the next token is a valid byte.
            if (sc.hasNextByte()) {
                return sc.nextByte(); // Read the valid byte.
            } else {
                System.out.println("Invalid input! Enter a byte from -128 to 127.");

                // Consume the invalid token; otherwise the loop checks it again.
                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }
    }

    // ------------------------------------------------------------
    // SHORT VALIDATION
    // ------------------------------------------------------------

    private static short readShort(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextShort()) {
                return sc.nextShort();
            } else {
                System.out.println("Invalid input! Enter a whole number from -32768 to 32767.");
                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }
    }

    // ------------------------------------------------------------
    // INT VALIDATION
    // ------------------------------------------------------------

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            // hasNextInt() returns true only when the next token can be read as int.
            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a whole number, such as 25.");
                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }
    }

    // ------------------------------------------------------------
    // LONG VALIDATION
    // ------------------------------------------------------------

    private static long readLong(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextLong()) {
                return sc.nextLong();
            } else {
                System.out.println("Invalid input! Please enter a valid long integer.");
                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }
    }

    // ------------------------------------------------------------
    // FLOAT VALIDATION
    // ------------------------------------------------------------

    private static float readFloat(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextFloat()) {
                float value = sc.nextFloat();

                // Scanner's numeric check may accept special values such as NaN.
                // This extra check accepts only finite float values.
                if (Float.isFinite(value)) {
                    return value;
                }

                System.out.println("Invalid input! NaN and infinity are not accepted.");
            } else {
                System.out.println("Invalid input! Enter a decimal number, such as 12.5.");
            }

            // Consume the invalid/special token before asking again.
            String invalidInput = sc.next();
            System.out.println("You entered: " + invalidInput);
        }
    }

    // ------------------------------------------------------------
    // DOUBLE VALIDATION
    // ------------------------------------------------------------

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Invalid input! NaN and infinity are not accepted.");
            } else {
                System.out.println("Invalid input! Enter a decimal number, such as 99.99.");
            }

            String invalidInput = sc.next();
            System.out.println("You entered: " + invalidInput);
        }
    }

    // ------------------------------------------------------------
    // CHAR VALIDATION
    // ------------------------------------------------------------

    private static char readChar(String message) {
        while (true) {
            System.out.print(message);

            // There is no hasNextChar() method in Scanner.
            // hasNext() checks whether a token exists; next() reads that token.
            if (sc.hasNext()) {
                String input = sc.next();

                if (input.length() == 1) {
                    return input.charAt(0);
                }

                System.out.println(
                    "Invalid input! Enter exactly one character, such as A or #."
                );
            }
        }
    }

    // ------------------------------------------------------------
    // BOOLEAN VALIDATION
    // ------------------------------------------------------------

    private static boolean readBoolean(String message) {
        while (true) {
            System.out.print(message);

            // hasNextBoolean() checks for true or false (case-insensitive).
            if (sc.hasNextBoolean()) {
                return sc.nextBoolean();
            } else {
                System.out.println("Invalid input! Enter only true or false.");

                String invalidInput = sc.next();
                System.out.println("You entered: " + invalidInput);
            }
        }
    }

    // ------------------------------------------------------------
    // STRING VALIDATION
    // ------------------------------------------------------------

    private static String readString(String message) {
        while (true) {
            System.out.print(message);

            // nextLine() reads the complete line, including spaces.
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty! Please enter your name.");
        }
    }
}

/*
 * IMPORTANT SCANNER METHODS
 *
 * hasNextByte()    : Checks whether the next token is a valid byte.
 * hasNextShort()   : Checks whether the next token is a valid short.
 * hasNextInt()     : Checks whether the next token is a valid int.
 * hasNextLong()    : Checks whether the next token is a valid long.
 * hasNextFloat()   : Checks whether the next token is a valid float.
 * hasNextDouble()  : Checks whether the next token is a valid double.
 * hasNextBoolean() : Checks whether the next token is true or false.
 * hasNext()        : Checks whether another token is available.
 * next()           : Reads the next token.
 * nextLine()       : Reads the complete remaining line.
 *
 * IMPORTANT:
 * 1. hasNext...() checks the next token but does not consume it.
 * 2. next...() reads/consumes the token.
 * 3. If validation fails, call next() to discard the invalid token.
 *    Otherwise, the loop will keep checking the same invalid token.
 * 4. Scanner has no hasNextChar() method. Read a token and check length.
 * 5. nextLine() reads spaces; next() reads only one token.
 *
 * COMPILE:
 *     javac ScannerHasNextValidation.java
 *
 * RUN:
 *     java ScannerHasNextValidation
 */
