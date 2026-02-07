// Program: calculatorApp.java
// Grant Dresser
// 2/6/2026

import java.util.Scanner;

public class calculatorApp {
    public static void main(String[] args) {


        // User input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the value for x: ");
        double x = input.nextDouble();

        System.out.print("Enter the value for y: ");
        double y = input.nextDouble();

        // Calculations

        double sum = x + y;
        double product = x * y;
        double quotient = x / y;
        double power = Math.pow(x, y);
        double logBaseYofX = Math.log(x) / Math.log(y);

        // Output
        
        System.out.println("\nResults:");
        System.out.println("Sum (x + y): " + sum);
        System.out.println("Product (x * y): " + product);
        System.out.println("Quotient (x / y): " + quotient);
        System.out.println("Power (x^y): " + power);
        System.out.println("Log base y of x: " + logBaseYofX);

        input.close();

    }

}

