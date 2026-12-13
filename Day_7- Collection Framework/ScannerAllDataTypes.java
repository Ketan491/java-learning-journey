import java.util.Scanner;

/**
 * Complete Scanner input and validation example.
 * Accepts all 8 primitive data types plus String.
 *
 * Teaching approach:
 * - Read every input as a complete line using nextLine().
 * - Convert numeric text using wrapper-class parse methods.
 * - Repeat input until valid data is supplied.
 * - Catch NumberFormatException for invalid numeric input.
 */
public class ScannerAllDataTypes {

    // One Scanner is shared by all methods in this program.
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== JAVA SCANNER INPUT VALIDATION ===\n");

        byte byteValue = readByte("Enter byte (-128 to 127): ");
        short shortValue = readShort("Enter short (-32768 to 32767): ");
        int intValue = readInt("Enter int: ");
        long longValue = readLong("Enter long: ");
        float floatValue = readFloat("Enter float decimal: ");
        double doubleValue = readDouble("Enter double decimal: ");
        char charValue = readChar("Enter exactly one character: ");
        boolean booleanValue = readBoolean("Enter true or false: ");
        String stringValue = readNonEmptyString("Enter your full name: ");

        System.out.println("\n=== VALIDATED INPUTS ===");
        System.out.println("byte    : " + byteValue);
        System.out.println("short   : " + shortValue);
        System.out.println("int     : " + intValue);
        System.out.println("long    : " + longValue);
        System.out.println("float   : " + floatValue);
        System.out.println("double  : " + doubleValue);
        System.out.println("char    : " + charValue);
        System.out.println("boolean : " + booleanValue);
        System.out.println("String  : " + stringValue);
        System.out.println("\nAll inputs were validated successfully!");

        /*
         * This is a standalone program, so we close the Scanner after
         * the final input. Closing a Scanner wrapping System.in also
         * closes System.in. In a larger application where other code
         * still needs keyboard input, keep the shared Scanner open and
         * manage System.in at the application level.
         */
        sc.close();
    }

    // BYTE: parseByte converts text to byte and checks its allowed range.
    private static byte readByte(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                return Byte.parseByte(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid byte! Enter a whole number from -128 to 127.");
            }
        }
    }

    // SHORT: parseShort converts text to short and checks its allowed range.
    private static short readShort(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                return Short.parseShort(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid short! Enter a whole number from -32768 to 32767.");
            }
        }
    }

    // INT: parseInt accepts whole numbers such as 25, -10 and 0.
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer! Example of valid input: 25 or -10.");
            }
        }
    }

    // LONG: parseLong accepts whole numbers within the long range.
    private static long readLong(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid long! Enter a valid whole number.");
            }
        }
    }

    // FLOAT: parseFloat converts decimal text; isFinite rejects NaN/infinity.
    private static float readFloat(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                float value = Float.parseFloat(input);
                if (Float.isFinite(value)) {
                    return value;
                }
                System.out.println("Invalid float! Enter a finite decimal number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid float! Example: 12.5 or -3.25.");
            }
        }
    }

    // DOUBLE: similar to float, but double supports greater precision.
    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isFinite(value)) {
                    return value;
                }
                System.out.println("Invalid double! Enter a finite decimal number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid double! Example: 99.99 or -0.75.");
            }
        }
    }

    // CHAR: accepts exactly one non-whitespace character.
    private static char readChar(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (input.length() == 1) {
                return input.charAt(0);
            }
            System.out.println("Invalid character! Enter exactly one character, such as A or #.");
        }
    }

    // BOOLEAN: explicitly checks true/false; parseBoolean alone treats
    // every text other than "true" as false, which can hide invalid input.
    private static boolean readBoolean(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("true")) {
                return true;
            }
            if (input.equalsIgnoreCase("false")) {
                return false;
            }
            System.out.println("Invalid boolean! Type only true or false.");
        }
    }

    // STRING: nextLine accepts spaces; trim removes leading/trailing spaces.
    private static String readNonEmptyString(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Name cannot be empty! Please enter some text.");
        }
    }
}

/*
 * WHY USE nextLine() FOR ALL INPUTS?
 *
 * Reading each value as a String and then parsing it avoids the common
 * Scanner issue where nextInt() leaves the newline behind and a following
 * nextLine() reads that leftover newline as an empty String.
 *
 * SAMPLE INVALID INPUTS AND VALIDATION:
 *
 * Byte:    200       -> rejected (outside byte range)
 * Short:   hello     -> rejected (not a number)
 * Int:     12.5      -> rejected (int must be a whole number)
 * Long:    999abc    -> rejected (not a valid long)
 * Float:   NaN       -> rejected (not finite)
 * Double:  9.99      -> accepted
 * Char:    AB        -> rejected (more than one character)
 * Boolean: yes       -> rejected (must be true or false)
 * String:  blank     -> rejected (must not be empty)
 *
 * COMPILE AND RUN:
 * javac ScannerAllDataTypes.java
 * java ScannerAllDataTypes
 *
 * TOPICS COVERED:
 * Scanner, nextLine(), wrapper classes, parse methods, try-catch,
 * NumberFormatException, while loop, if-else, String methods,
 * charAt(), validation and resource management.
 */
