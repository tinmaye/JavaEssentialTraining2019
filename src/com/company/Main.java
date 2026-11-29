package com.company;

public class Main {

    public static void main(String[] args) {
        // --- BLOCK 1: String Length ---
        // Inferred type ('var') + String Interning in shared String Pool
        var s1 = "Welcome to California!";
        // .length() counts every character, including spaces and punctuation (Output: 22)
        System.out.println("length of string: " + s1.length());

        // --- BLOCK 2: Finding Substring Position ---
        // .indexOf() returns the 0-based starting index of "California" (Output: 11)
        int position = s1.indexOf("California");
        System.out.println("The position is " + position);
        int position1 = s1.indexOf(s1);
        System.out.println(position1);; // Returns 0 (full string starts at index 0)

        // --- BLOCK 3: Extracting a Substring ---
        // .substring(index) cuts from that index to the end of the string
        var sub = s1.substring(position);// Using variable index -> Output: "California!"
        var sub1= s1.substring(11); // Using hardcoded index -> Output: "California!"
        System.out.println(sub);
        System.out.println(sub1);

        // --- BLOCK 4: Trimming Whitespace & Immutability ---
        // Explicit type ('String') with 5 trailing spaces at the end
        String s2 = "Welcome!       ";
        var len = s2.length();
        System.out.println(len);// Output: 16(8 characters + 7trailing spaces)
        // .trim() removes leading/trailing (white)spaces and returns a NEW string box in memory
        var trimmed = s2.trim();
        System.out.println(s2);//Original s2 is unchanged ("Welcome!     ")
        System.out.println(s2.length());// Output: 15 (still includes the 7 trailing spaces)
        System.out.println(trimmed);// Prints "Welcome!" without the trailing spaces
        System.out.println(trimmed.length());// Output: 8 (spaces removed)

    }
}
