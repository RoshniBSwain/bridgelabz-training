package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();

        if (number > 0) {

            int formulaSum = number * (number + 1) / 2;
            int sum = 0;
            int counter = 1;

            while (counter <= number) {
                sum = sum + counter;
                counter++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + sum);

            if (formulaSum == sum) {
                System.out.println("Both results are equal");
            } else {
                System.out.println("Both results are not equal");
            }

        } else {
            System.out.println("Enter a natural number");
        }

        sc.close();
    }
}
