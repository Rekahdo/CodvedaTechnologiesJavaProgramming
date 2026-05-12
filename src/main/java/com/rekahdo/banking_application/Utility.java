package com.rekahdo.banking_application;

import java.util.Random;

public class Utility {

    public static Integer codeGen = 100;
    public static Integer stateGen = 0;
    private static final Random random = new Random();

    public static Integer codeGen(){
        return ++codeGen;
    }

    public static Integer stateGen(){
        return --stateGen;
    }

    public static void delimeter(boolean single, boolean small){
        String delimeter = small ? "=".repeat(50) : "=".repeat(100);
        if(single)
            System.out.printf("\n%s\n", delimeter);
        else {
            System.out.printf("\n%s", delimeter);
            System.out.printf("\n%s\n", delimeter);
        }
    }

    public static void delimeter(boolean single){
        delimeter(single, false);
    }

    public static void delimeter(){
        delimeter(true, false);
    }

    public static void printError(StatusCode error, boolean doubleNewline){
        System.out.printf("Error: (%d) - %s\n%s", error.code, error.message, doubleNewline ? "\n" : "");
        delimeter();
    }

    public static void printError(StatusCode error){
        printError(error, false);
    }

    public static String generateAcctNumber(){
        return String.valueOf(random.nextLong(100000, 999999));
    }

}
