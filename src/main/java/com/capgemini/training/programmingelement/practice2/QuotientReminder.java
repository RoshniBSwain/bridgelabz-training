import java.util.Scanner;
public class QuotientReminder{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the first number: ");
		double a=scanner.nextDouble();
		System.out.println("Enter the second number: ");
		double b=scanner.nextDouble();
		double quotient=a/b;
		int reminder=(int)a%(int)b;
		System.out.println("Quotient is: " +quotient + " and Reminder is: " +reminder);
		scanner.close();
	}
}
		