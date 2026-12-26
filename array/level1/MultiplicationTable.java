
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = sc.nextInt();

        int arr[] = new int[10];

        for (int i = 1; i <= 10; i++) {
            arr[i - 1] = number * i;
        }

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " * " + i + " = " + arr[i - 1]);
        }

        sc.close();
    }
}
