package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class BMI {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();

        // Convert height from cm to meter
        double heightInMeter = height / 100;

        // Calculate BMI
        double bmi = weight / (heightInMeter * heightInMeter);

        System.out.println("BMI: " + bmi);

        // Determine weight status
        if (bmi < 18.5) {
            System.out.println("Weight Status: Underweight");
        } 
        else if (bmi < 25) {
            System.out.println("Weight Status: Normal weight");
        } 
        else if (bmi < 30) {
            System.out.println("Weight Status: Overweight");
        } 
        else {
            System.out.println("Weight Status: Obese");
        }

        sc.close();
    }
}
