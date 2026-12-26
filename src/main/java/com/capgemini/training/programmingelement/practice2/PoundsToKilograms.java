import java.util.Scanner;
public class PoundsToKilograms{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the weight in pounds: ");
		double weigh=scanner.nextDouble();
		double kilo=weigh/2.2;
		System.out.println("The" +weigh+ " in pounds is" +kilo+ " kilograms");
		scanner.close();
	}
}