import java.util.Scanner;
public class IntOperation{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter three Numbers: ");
		int a=scanner.nextInt();
		int b=scanner.nextInt();
		int c=scanner.nextInt();
		int res1=a+b*c;
		int res2=a*b+c;
		int res3=c+a/b;
		int res4=a%b+c;
		System.out.println("The result of operations are: " +res1+ "," +res2+ "," +res3+ " and" +res4);
		scanner.close();
	}
}