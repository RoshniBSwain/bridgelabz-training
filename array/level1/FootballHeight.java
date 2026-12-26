
import java.util.Scanner;

public class FootballHeight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double heights[] = new double[11];
        double sum = 0.0;
        double mean;

        for (int i = 0; i < 11; i++) {
            System.out.println("Enter height of player " + (i + 1) + ":");
            heights[i] = sc.nextDouble();

            sum = sum + heights[i];
        }

        mean = sum / 11;

        System.out.println("Total height = " + sum);
        System.out.println("Mean height of football team = " + mean);

        sc.close();
    }
}
