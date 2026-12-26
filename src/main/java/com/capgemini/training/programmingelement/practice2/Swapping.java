import java.util.Scanner;
public class Swapping{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the first number: ");
		int a=scanner.nextInt();
		System.out.println("Enter the second number: ");
		int b=scanner.nextInt();
		int temp=a;
		a=b;
		b=a;
		System.out.println("Swapped numbers are: " +a +" and" +b);
		scanner.close();
	}
}