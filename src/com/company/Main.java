package com.company;

public class Main {

    public static void main(String[] args) {
        // --- BLOCK 1: String Literals & Reference Comparison (==) ---String Interpolation
        // Both s1 and s2 point to the same object in Java's String Pool
        // String Interning: Java saves RAM by pointing identical string literals to one shared memory address
        // Explicit Declaration (make s1 as string) Type Inference (guess it is text and treat s2 as string)  
        String s1 = "Hello!";
        var s2 = "Hello!"; // String Interning: reuses s1's memory address to save RAM
        // '==' equal operator - compares memory references (addresses), not the actual text
        // '==' Checks if both labels point to the same memory address (same box)
        if (s1 == s2){
            System.out.println("They match!");// Runs: same memory reference
        } else {        
            System.out.println("They don't match");
        }

        // --- BLOCK 2: 'new String()' & Reference Comparison (==) ---
        //Strings are object
        // 'new' forces Java to create two separate objects in heap memory
        String s3 = new String("Hello!");
        String s4 = new String("Hello!");
        // '==' checks memory location, which are different for s3 and s4
        if (s3 == s4){
            System.out.println("They match!");
        } else {        
            System.out.println("They don't match");// Runs: different memory addresses
        }
        
        // --- BLOCK 3: Content Comparison using .equals() ---
        // .equals() compares the actual characters inside the strings (case-sensitive)
        // .equals() Checks if the text inside both boxes has the exact same letters
         if (s3.equals(s4)){
            System.out.println("They match!");// Runs: both contain "Hello!"
        } else {        
            System.out.println("They don't match");
        }

        // --- BLOCK 4: Case-Sensitive Comparison ---
        var s5 ="HELLO!";
        // .equals() checks exact character case ("Hello!" vs "HELLO!")
        if (s3.equals(s5)) {
            System.out.println("They match!");
        } else {        
            System.out.println("They don't match");// Runs: uppercase vs lowercase mismatch
        }
        
        // --- BLOCK 5: Case-Insensitive Comparison ---
        var s6 ="HELLO!";
        // .equalsIgnoreCase() compares text while ignoring uppercase/lowercase differences
        if (s3.equalsIgnoreCase(s6)) {
            System.out.println("They match!");// Runs: text matches ignoring case
        } else {        
            System.out.println("They don't match");
        }
    }
}
