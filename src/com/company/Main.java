package com.company;

public class Main {

    public static void main(String[] args) {

        // Declare and initialize clothing item details        
        var item = "Shirt";
        var size = "M";
        var price = 14.99;
        var color = "Red";

        // Define a template using format specifiers (%s = String, %f = decimal float)
        // %.2f rounds to 2 decimal places (default %f uses 6 decimal places)
        // Insert the variables into the template to create the formatted string
         // Print the final formatted output to the console
        var template = "Clothing item: %s, size %s, color %s,  $%.2f";
        var itemString = String.format(template, item, size, color, price);
        System.out.println(itemString);

    }
}
