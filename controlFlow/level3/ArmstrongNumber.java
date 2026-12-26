package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int originalNumber = number;
        int sum = 0;

        if (number >= 0) {

            while (originalNumber != 0) {

                // Extract the last digit
                int digit = originalNumber % 10;

                // Find the cube of the digit
                int cube = digit * digit * digit;

                // Add cube to sum
                sum = sum + cube;

                // Remove the last digit
                originalNumber = originalNumber / 10;
            }

            if (number == sum) {
                System.out.println(number + " is an Armstrong Number");
            } else {
                System.out.println(number + " is not an Armstrong Number");
            }

        } else {
            System.out.println("Enter a non-negative integer");
        }

        sc.close();
    }
}
