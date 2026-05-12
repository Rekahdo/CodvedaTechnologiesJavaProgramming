package com.rekahdo.factorial_calculator;

public class Recursion {

    private static long recursion(int num){
        if (num  < 0)
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");

        if(num == 0 || num == 1)
            return 1;

        return num * recursion(num - 1);
    }

    public static void main(String[] args) {
        System.out.println(recursion(5));
    }

    /*
        5 * (num == 4 * (num == 3 * (num == 2 * (num == 1 * (num == 0, returns 1)))))
        5 * (4 * (3 * (2 * (1 * 1))))
        5 * (4 * (3 * (2 * 1)))
        5 * (4 * (3 * 2))
        5 * (4 * 6)
        5 * 24
        120
    */

}