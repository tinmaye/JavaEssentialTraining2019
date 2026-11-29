// Title: Checking Which Quarter of the Year the Current Month Is In
package com.company;

// Import LocalDateTime to access the computer's current date and time
import java.time.LocalDateTime;
import java.util.Scanner;// Unused right now (yellow warning) because Scanner lines are commented out

public class Main {

    public static void main(String[] args) {
        // var scanner = new Scanner(System.in);
        // System.out.print("Enter a month number (1-12): ");
        // var monthNumber = scanner.nextInt();

        // --- BLOCK 1: Get the Current Month Automatically ---
        var now = LocalDateTime.now(); // Grabs today's current date and time from your PC
        var monthNumber = now.getMonthValue();// Extracts the month as an integer (1 = Jan ... 12 = Dec)

        // Declare an empty String variable to hold the final result message
        String message;
        
        // if (monthNumber <1 || monthNumber > 12){
        //     message = "This isn't a valid month!";
        // }
        // else if

        // --- BLOCK 2: Determine Which Quarter the Month Falls Into ---
        if (monthNumber <= 3) {
            // Runs if month is 1, 2, or 3 (Jan - Mar)
                message = "this is in Quarter 1!";
            }
                else if (monthNumber <= 6){
                    // Runs if month is 4, 5, or 6 (Apr - Jun; already passed the <= 3 check above)
                    message = "this is in Quarter 2!";
                }
                    else {
                        // Runs for any remaining month from 7 to 12 (Jul - Dec)
                        message = "this isn't in the first half of the year";
                    }
        // Print the matching quarter message to the console            
        System.out.println(message);
    }
}    


