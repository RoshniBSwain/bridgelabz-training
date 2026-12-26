package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int count = 0;

        // Handle zero separately
        if (number == 0) {
            count = 1;
        } else {

            // Handle negative numbers
            number = Math.abs(number);

            while (number != 0) {

                // Remove the last digit
                number = number / 10;

                // Increase digit count
                count++;
            }
        }

        System.out.println("Number of digits: " + count);

        sc.close();
    }
}
