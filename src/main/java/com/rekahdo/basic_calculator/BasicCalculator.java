
package com.rekahdo.basic_calculator;

import java.util.*;

public class BasicCalculator {

    private static final Scanner scanner = new Scanner(System.in);

    private static final Operation add = new Operation("Addition", "+");
    private static final Operation sub = new Operation("Substraction", "-");
    private static final Operation mul = new Operation("Multiplication", "*");
    private static final Operation div = new Operation("Division", "/");
    private static final Operation end = new Operation("End");

    private static final List<Integer> ids = Operation.retrieveIds();
    private static final Integer firstId = Operation.retrieveFirstId();
    private static final Integer lastId = Operation.retrieveLastId();

    private static boolean isZero;

    public static int addition(int num1, int num2){
        return num1 + num2;
    }

    public static int subtraction(int num1, int num2){
        return num1 - num2;
    }

    public static int multiplication(int num1, int num2){
        return num1 * num2;
    }

    public static int division(int dividend, int divisor){
        if(divisor == 0) {
            System.out.println("Error: Cannot divide by zero");
            isZero = true;
            return 0;
        }

        isZero = false;
        return dividend / divisor;
    }

    // Collect User Operation
    private static int enterOperation(){
        System.out.printf("\n%s", "=".repeat(20));
        System.out.printf("\nEnter operator (%d - %d) = ", firstId, lastId);
        return scanner.nextInt();
    }

    // Collect User First Number
    private static int enterFirstNum(){
        System.out.print("\nEnter first number = ");
        return scanner.nextInt();
    }

    // Collect User Second Number
    private static int enterSecondNum(){
        System.out.print("Enter second number = ");
        return scanner.nextInt();
    }

    public static void main(String[] args){
        System.out.println("Basic Calculator");
        System.out.println("Possible Operations");
        Operation.getInstances().forEach(op -> System.out.printf("%d. %s%s", op.getId(), op.getName(),
                op.getSign() != null ? String.format(": (%s)\n", op.getSign()) : "\n"));

        while(true){
            int num1 = 0, num2 = 0, operator = 0;

            // Operation
            try {
                operator = enterOperation();
            }catch (InputMismatchException e){
                throw new InputMismatchException("Error: Invalid input type! Numbers only");
            }

            if (operator == 5) {
                System.out.println("Arithmetic Operation Ended");
                break;
            }else {
                Optional<Operation> optional = Operation.findById(operator);
                if(optional.isPresent())
                    System.out.println("Operation: " + optional.get().getName());
                else {
                    System.out.println("Option not found.");
                    continue;
                }
            }

            // First Number
            try {
                num1 = enterFirstNum();
            }catch (InputMismatchException e){
                throw new InputMismatchException("Error: Invalid input type! Numbers only");
            }

            // Second Number
            try {
                num2 = enterSecondNum();
            }catch (InputMismatchException e){
                throw new InputMismatchException("Error: Invalid input type! Numbers only");
            }

            switch (operator){
                case 1:
                    System.out.printf("Addition: %d + %d = %d\n", num1, num2, addition(num1, num2));
                    break;
                case 2:
                    System.out.printf("Substraction: %d - %d = %d\n", num1, num2, subtraction(num1, num2));
                    break;
                case 3:
                    System.out.printf("Multiplication: %d * %d = %d\n", num1, num2, multiplication(num1, num2));
                    break;
                case 4: {
                    int res = division(num1, num2);
                    if (!isZero)
                        System.out.printf("Division: %d / %d = %d\n", num1, num2, res);
                } break;
                default: System.out.println("Operation not available"); break;
            }

            System.out.println("=".repeat(20));
        }
    }

}
