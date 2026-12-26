
import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();

        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Input height and weight
        for (int i = 0; i < number; i++) {

            System.out.println("\nPerson " + (i + 1));

            do {
                System.out.print("Enter height in meters: ");
                personData[i][0] = sc.nextDouble();

                if (personData[i][0] <= 0) {
                    System.out.println("Please enter a positive height!");
                }

            } while (personData[i][0] <= 0);

            do {
                System.out.print("Enter weight in kg: ");
                personData[i][1] = sc.nextDouble();

                if (personData[i][1] <= 0) {
                    System.out.println("Please enter a positive weight!");
                }

            } while (personData[i][1] <= 0);

            personData[i][2] = personData[i][1] /
                    (personData[i][0] * personData[i][0]);

            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            }
            else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal weight";
            }
            else if (personData[i][2] < 30) {
                weightStatus[i] = "Overweight";
            }
            else {
                weightStatus[i] = "Obese";
            }
        }

        System.out.println("\n-------- BMI REPORT --------");

        System.out.printf("%-10s %-10s %-10s %-15s%n",
                "Height", "Weight", "BMI", "Status");

        for (int i = 0; i < number; i++) {

            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s%n",
                    personData[i][0],
                    personData[i][1],
                    personData[i][2],
                    weightStatus[i]);
        }

        sc.close();
    }
}
