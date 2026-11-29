//Title-Java Rule Switch Statement with LocalDateTime
package com.company;// Defines the folder/namespace for this class

import java.time.LocalDateTime;// Imports the class needed to get current date and time

public class Main {// Defines the main application class

    public static void main(String[] args) {// Program entry point where execution begins

        var now = LocalDateTime.now();// Gets the current date and time from the system clock
        var monthNumber = now.getMonthValue();// Extracts the month as a number (1 = Jan, 12 = Dec)

        // Modern rule switch: uses '->' so each case stops automatically without 'break'
        switch (monthNumber) {
            case 1 -> System.out.println("This month is January");// Runs if monthNumber is 1
            case 2 -> System.out.println("This month is February");// Runs if monthNumber is 2
            case 3 -> System.out.println("This month is March");// Runs if monthNumber is 3
            case 9, 10, 11 -> System.out.println("It's the 4th quarter");// Matches 9, 10, or 11
            default -> System.out.println("You chose the another month");// Fallback for all other months
        }// Ends switch block

    }// Ends main method
}// Ends Main class

// // Traditional switch statement evaluating the integer value of monthNumbe
//         switch (monthNumber) {
//             case 1:// Checks if monthNumber equals 1 (January)
//                 System.out.println("This month is January");
//                 break;// Exits the switch block to prevent falling into case 2
//             case 2: // Checks if monthNumber equals 2 (February)
//                 System.out.println("This month is February");
//                 break;// Exits the switch block
//             case 3:// Checks if monthNumber equals 3 (March)
//                 System.out.println("This month is March");
//                 break;// Exits the switch block                                
//             //Case Stacking , Fall-Through (or Intentional Fall-Through)
//             case 9:// Intentional fall-through: 9 (September)...
//             case 10:// ...10 (October)...
//             case 11: // ...and 11 (November) all share the same code below
//                 System.out.println("It's the 4th quarter");
//                 break;// Exits the switch block after printing the quarter message
//             default:// Fallback branch: runs if monthNumber does not match any case above
//                 System.out.println("You chose the another month");
//                 break;; // Exits the switch block (optional at the very end)
//         }

//     }
// }
