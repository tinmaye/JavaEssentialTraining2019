//Title: 5 Ways to Iterate Through a Java Array (or Looping Over Arrays in Java)
//1. Standard for Loop (Index-Based)
//2. Enhanced for-each Loop (Explicit Type)
//3. Enhanced for-each Loop with Local Variable Type Inference (var)
//4. Counter-Controlled while Loop (Entry-Controlled)
//5. Counter-Controlled do-while Loop (Exit-Controlled)-No seperate } needed

package com.company;// Organizes this class into the com.company package

public class Main { // Defines the main application class

     
    // Entry point of the Java application. @param args Command-line arguments passed to the program
    /**
     * @param args
     */

    public static void main(String[] args) {// Main method where program execution begins

        // Declare and initialize a String array containing all 12 months (indices 0 to 11)
        String[] months =
                {"January", "February", "March",
                        "April", "May", "June",
                        "July", "August", "September",
                        "October", "November", "December"};

        // for Loop through each element of the array from index 0 up to months.length - 1 (11)            
        for (int i = 0; i < months.length; i++){
            System.out.println(months[i]); // Prints each month (index 'i') on a new line as the loop repeats (all 12 total)

            // // Enhanced for-each loop: iterates through every element in 'months' array automatically
            // for (String month : months) {// Assigns each element to 'month' one by one
            // System.out.println(month); // Prints each month on a new line as the loop repeats (all 12 total)

            // // Enhanced for-each loop: 'var' automatically infers the 'String' type from 'months'                        
            // for (var month : months) {
            // System.out.println(month);// Prints each month on a new line as the loop repeats (all 12 total)

            // // Counter-controlled while loop: prints each month from index 0 to 11            
            // var whileCounter = 0;// Initializes loop counter at index 0 (infers 'int' type)
            // while (whileCounter < months.length){// Repeats as long as counter is less than 12 (0 to 11)
            //     System.out.println(months[whileCounter]);// Prints each month on its own line (12 lines total)
            //     whileCounter++;// Increments counter by 1 so the loop moves forward and eventually stops

            // // Counter-controlled while loop: prints each month from index 0 to 11
            // var doCounter = 0;// Initializes loop counter at index 0
            //     while (doCounter < months.length){ // Repeats as long as counter is less than 12
            //     System.out.println(months[doCounter]);// Prints each month on its own line (12 lines total)
            //     doCounter++;; // Increments counter by 1 to move to the next index

        }// End of for loop
    } // End of main method
}// End of Main class


//             // Exit-controlled do-while loop: runs at least once before checking the condition
//             var doCounter = 0; // Initializes loop counter at index 0
//             do {
//                 System.out.println(months[doCounter]); // Prints each month on its own line (12 lines total)
//                 doCounter++; // Increments counter by 1 to move to the next index
//             } while (doCounter < months.length); // Checks condition AFTER running (note the semicolon ';')
//     } // End of main method
// }// End of Main class




