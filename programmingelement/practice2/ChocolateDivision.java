import java.util.Scanner;
public class ChocolateDivision{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter number of chocolates: ");
		int n=scanner.nextInt();
		System.out.println("Enter number of children: ");
		int m=scanner.nextInt();
		int choco=n/m;
		int rem=n%m;
		System.out.println("Each child gets: " +choco);
		System.out.println("Remaining chocolates: "+rem);
		scanner.close();
	}
}