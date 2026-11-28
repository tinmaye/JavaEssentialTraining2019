package com.company;

public class Main {

    public static void main(String[] args) {
        int result = 10 + 12;
        String answer = "The answer is " + result;
        System.out.println(answer);
        //String is an object, so we can get its class name directly    
        System.out.println(answer.getClass());
        //primitive types are not objects, so we have to cast them to Object to get their class name
        System.out.println(((Object) result).getClass().getName());

        String howMany = 20 + " things";
        System.out.println(howMany);

        var result2 = 10 + 20;
        System.out.println(result2);
        System.out.println(((Object) result2).getClass().getName());
        
        //int is a primitive type, so we have to cast it to Object to get its class name
        //We can also use Integer.toString() to convert an int to a String
        int intValue = 42;
        var fromInt = Integer.toString(intValue);
        System.out.println(fromInt);
        System.out.println(((Object) fromInt).getClass().getName());

        //boolean is a primitive type, so we have to cast it to Object to get its class name
        //We can also use Boolean.toString() to convert a boolean to a String
        boolean boolValue = true;
        System.out.println(boolValue);
        System.out.println(((Object) boolValue).getClass().getName());
        var fromBool = Boolean.toString(boolValue);
        System.out.println(boolValue);
        System.out.println(((Object) fromBool).getClass().getName());

        //long is a primitive type, so we have to cast it to Object to get its class name
        //We can also use Long.toString() to convert a long to a String
        long longValue = 10_000_000;
        var fromLong = Long.toString(longValue);
        System.out.println(fromLong);
        System.out.println(((Object) fromLong).getClass().getName());
    }
}
