import java.util.Scanner;

public class Voting{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		
		int arr[]=new int[10];
		System.out.println("Enter the age of 10 students: ");
		for (int i=0; i<10; i++){
			arr[i]=scanner.nextInt();
		}
		
		for(int i=0; i<10; i++){
		    if(arr[i]<0) System.out.println("Invalid age");
			else if(arr[i]<18) System.out.println("Not Eligible for voting");
			else System.out.println("Eligible for voting");
		}
		scanner.close();
	}
}