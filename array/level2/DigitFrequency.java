
import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num, temp, count = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        temp = num;

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        // Create arrays
        int[] digits = new int[count];
        int[] frequency = new int[10];

        temp = num;

        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp = temp / 10;
        }

        for (int i = 0; i < count; i++) {
            frequency[digits[i]]++;
        }

        System.out.println("Digit\tFrequency");

        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println(i + "\t" + frequency[i]);
            }
        }

        sc.close();
    }
}
