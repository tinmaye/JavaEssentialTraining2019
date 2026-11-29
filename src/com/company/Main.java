// Title: Reading User Input and Adding Two Numbers with Scanner
package com.company;

// Import the Scanner tool from Java's utility library so we can read user keyboard input
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Create a Scanner object connected to the keyboard (System.in)
        var scanner = new Scanner(System.in);
        // --- BLOCK 1: Reading Text (String) ---
        System.out.print("Enter text and anyhing (nextLine) : ");// print() keeps the cursor on the same line
        var input =scanner.nextLine();// Waits for user to type text (nextline-string) (keep it in RAM) and press Enter
        System.out.println(input);// Prints the text back on a new line

        // --- BLOCK 2: Reading Whole Numbers (int) ---
        System.out.print("Enter a integer (nextInt): ");
        var number1 =scanner.nextInt(); // Reads the first  whole number (nextInt) (int)
        System.out.print("Enter a integer (nextInt): ");
        var number2 =scanner.nextInt();// Reads the second whole number (int)

        // --- BLOCK 3: Adding & Printing Result ---qw
        var sum = number1 + number2;// Adds both integers together
        System.out.println(sum);// Prints the total sum

        // --- BLOCK 4: Reading a Single Word (String) ---
        System.out.print("Enter a single-word-anything(next): "); // Prompt keeps cursor on the same line
        var oneword =scanner.next();// Captures a single word (stops at first space)
        System.out.println(oneword);// Prints the word from RAM onto a new line

        // --- BLOCK 5: Reading a Decimal Number (double) --
        System.out.print("Enter a decimal-number (nextDouble): "); 
        var dNumber =scanner.nextDouble(); // Captures a decimal (or whole) number into a double
        System.out.println(dNumber);// Prints the decimal number

        // --- BLOCK 6: Reading a Boolean (true/false) ---
        System.out.print("Enter a True or False (nextBoolean): "); 
        var bolean =scanner.nextBoolean();// Captures true/false (case-insensitive) into a boolean
        System.out.println(bolean);//Prints true or false
        
        // Closes Scanner to free system input resources
        scanner.close();
    }
}
