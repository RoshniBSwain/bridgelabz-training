import java.util.Scanner;
public class TotalIncome{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the salary: ");
		int salary=scanner.nextInt();
		System.out.println("Enter the bonus: ");
		int bonus=scanner.nextInt();
		int income=salary+bonus;
		System.out.println("Total income is: " +income);
		scanner.close();
	}
}