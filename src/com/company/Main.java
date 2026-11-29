// Title: Dividing Two Decimal Numbers Using Scanner
package com.company;
// Requirement: Import Scanner from java.util so Java can read keyboard input
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Scanner reads user input from the keyboard (System.in) and converts it into Java types
        var sc =new Scanner(System.in);
        // --- BLOCK 1: Read First Decimal Number ---  
        System.out.println("Enter a numeric value: ");// print() keeps cursor on the same line
        var d1 = sc.nextDouble(); //Reads first decimal (inferred as double)

        // --- BLOCK 2: Read Second Decimal Number ---
        System.out.print("Enter a numeric value: ");// Reads second decimal (inferred as double)
        var d2 = sc.nextDouble(); // Reads second decimal (inferred as double)

        // --- BLOCK 3: Divide & Display Result ---
        double result = d1/d2; // Explicit 'double' type for accurate decimal division

        System.out.println("The answer is " + result);// Prints final result on a new line

        // Requirement: Close Scanner when finished to prevent resource leaks (fixes yellow warning on 'sc')
        sc.close();
        



    }
}
