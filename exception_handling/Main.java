package com.exception_handling;

public class Main {
	public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            int result = a / b;   // risky code
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
        finally {
            System.out.println("Finally block executed");
        }

        System.out.println("Program continues...");
	}

}
