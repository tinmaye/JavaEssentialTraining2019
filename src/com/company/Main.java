// Title: Reading User Input and Adding Two Numbers with Scanner
package com.company;

// Import the Scanner tool from Java's utility library so we can read user keyboard input
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Create a Scanner object connected to the keyboard (System.in)
        var scanner = new Scanner(System.in);
        // --- BLOCK 1: Reading Text (String) ---
        System.out.print("Enter a value-text: ");// print() keeps the cursor on the same line
        var input =scanner.nextLine();// Waits for user to type text (nextline-string) (keep it in RAM) and press Enter
        System.out.println(input);// Prints the text back on a new line

        // --- BLOCK 2: Reading Whole Numbers (int) ---
        System.out.print("Enter a value-integer: ");
        var number1 =scanner.nextInt(); // Reads the first  whole number (nextInt) (int)
        System.out.print("Enter a value-integer: ");
        var number2 =scanner.nextInt();// Reads the second whole number (int)

        // --- BLOCK 3: Adding & Printing Result ---qw
        var sum = number1 + number2;// Adds both integers together
        System.out.println(sum);// Prints the total sum

        scanner.close();// Prints the total sum
    }
}
