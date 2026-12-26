
import java.util.Scanner;

public class FriendsAgeHeight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] friends = {"Amar", "Akbar", "Anthony"};
        int[] age = new int[3];
        double[] height = new double[3];

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter age of " + friends[i] + ":");
            age[i] = sc.nextInt();

            System.out.println("Enter height of " + friends[i] + " (in cm):");
            height[i] = sc.nextDouble();
        }

        int youngest = 0;
        int tallest = 0;

        // Find youngest and tallest
        for (int i = 1; i < 3; i++) {

            if (age[i] < age[youngest]) {
                youngest = i;
            }

            if (height[i] > height[tallest]) {
                tallest = i;
            }
        }

        System.out.println("\nYoungest Friend: " + friends[youngest]);
        System.out.println("Age: " + age[youngest]);

        System.out.println("\nTallest Friend: " + friends[tallest]);
        System.out.println("Height: " + height[tallest] + " cm");

        sc.close();
    }
}
