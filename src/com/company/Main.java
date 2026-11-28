package com.company;
import java.text.NumberFormat;
import java.text.DecimalFormat;
import java.util.Locale;



public class Main {

    public static void main(String[] args) {
        var doubleValue = 10_000_000.53;
        // 1. Format with default decimal & commas (10,000,000.53)
        var numF = NumberFormat.getNumberInstance();
        System.out.println("Number: " + numF.format(doubleValue));

        // 2. Round to whole integer without commas (10,000,001)
        var intF = NumberFormat.getIntegerInstance();
        System.out.println("Integer: " + intF.format(doubleValue));
        
        // 3. Turn off comma grouping so digits appear together without separators(10000001)
        intF.setGroupingUsed(false);
        System.out.println("Integer (no grouping): " + intF.format(doubleValue));

         // 4. Format number using the computer's default Locale region (US, $)
        var locale = Locale.getDefault();
        var localFormatter = NumberFormat.getNumberInstance(locale);
        System.out.println("Localized Number: " + localFormatter.format(doubleValue));

        // 5. Format number using a specific Thai Locale (th, TH)
        var locale1 = Locale.of("th", "TH");
        var localFormatter1 = NumberFormat.getNumberInstance(locale1);
        System.out.println("Localized Number1: " + localFormatter1.format(doubleValue));

        // 6. Format as currency using the default system currency symbol (e.g., $)
        var currencyFormatter = NumberFormat.getCurrencyInstance();
        System.out.println("Currency: " + currencyFormatter.format(doubleValue));

        // 7. Format as currency using the Thai Locale (adds the Thai Baht symbol ฿)        
        var currencyFormatter1 = NumberFormat.getCurrencyInstance(locale1);
        System.out.println("Currency: " + currencyFormatter1.format(doubleValue));
        
        // 8. Format with a custom pattern ($00.00 forces at least 2 digits before and after the decimal)
        var df = new DecimalFormat("$00.00");
        System.out.println("Decimal Format: " + df.format(1));
    }
}
