import java.util.Scanner;
public class KilometerToMiles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the distance in kilometers: ");
        double kilometer = scanner.nextDouble();

        double miles = kilometer * 0.621371;

        System.out.println("Distance in miles is: " + miles);

        scanner.close();
    }
}
