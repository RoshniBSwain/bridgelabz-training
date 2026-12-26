import java.util.Scanner;
public class AddTwoNumber{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		int a=scanner.nextInt();
		int b=scanner.nextInt();
		int sum=a+b;
		System.out.println("Sum = " +sum);
		scanner.close();
	}
}