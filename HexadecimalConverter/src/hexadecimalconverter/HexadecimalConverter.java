/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hexadecimalconverter;
import java.util.Scanner;

public class HexadecimalConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("========================================");
        System.out.println("      WELCOME TO HEXADECIMAL CONVERSION");
        System.out.println("========================================");

        do {
            System.out.println("\nPick a numeral system to convert:");
            System.out.println("1. Binary");
            System.out.println("2. Octal");
            System.out.println("3. Decimal");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number (1-4).");
                System.out.print("Enter your choice: ");
                sc.next(); // clear invalid input
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    convertNumbers(sc, "Binary");
                    break;
                case 2:
                    convertNumbers(sc, "Octal");
                    break;
                case 3:
                    convertNumbers(sc, "Decimal");
                    break;
                case 4:
                    System.out.println("\nThank you for using Hexadecimal Converter!");
                    break;
                default:
                    System.out.println("Invalid choice! Please choose between 1 and 4.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Handles multiple conversions
    public static void convertNumbers(Scanner sc, String type) {
        System.out.print("\nHow many numbers would you like to convert? ");
        int count = getValidInt(sc);

        for (int i = 1; i <= count; i++) {
            String input;
            while (true) {
                System.out.print("Input " + i + ": ");
                input = sc.next();

                if (isValidInput(input, type)) {
                    break;
                } else {
                    System.out.println("Invalid " + type + " number! Please try again.");
                }
            }

            try {
                String hex = toHex(input, type);
                System.out.println("→ Hexadecimal: " + hex + "\n");
            } catch (NumberFormatException e) {
                System.out.println("Conversion error! Please check your input.\n");
            }
        }
    }

    // Validate input according to the numeral system
    public static boolean isValidInput(String input, String type) {
        if (type.equals("Binary")) {
            return input.matches("[01]+");
        } else if (type.equals("Octal")) {
            return input.matches("[0-7]+");
        } else if (type.equals("Decimal")) {
            return input.matches("\\d+");
        } else {
            return false;
        }
    }

    // Convert to hexadecimal
    public static String toHex(String input, String type) {
        int decimalValue;
        if (type.equals("Binary")) {
            decimalValue = Integer.parseInt(input, 2);
        } else if (type.equals("Octal")) {
            decimalValue = Integer.parseInt(input, 8);
        } else {
            decimalValue = Integer.parseInt(input, 10);
        }
        return Integer.toHexString(decimalValue).toUpperCase();
    }

    // Validate integer input for number of conversions
    public static int getValidInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid number.");
            System.out.print("Try again: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
