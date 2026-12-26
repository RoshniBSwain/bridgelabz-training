import java.util.Scanner;
public class IntOperation{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		int arr[]=new int[5];
		
		for(int i=0; i<5; i++){
		    System.out.println("Enter a number: ");
			arr[i]=scanner.nextInt();
			if(arr[i]==0) System.out.println("It is zero");
			else if(arr[i]<0) System.out.println("It is a negative Number");
			else if(arr[i]>0){
			    if(arr[i]%2==0) System.out.println("It is an even number");
				else System.out.println("It is an odd number");
			}
		}
		
		if(arr[0]==arr[4]) System.out.println("The first and last numbers are equal");
		else if(arr[0]>arr[4]) System.out.println("The first number is greater than the last");
		else System.out.println("The first number is lesser than the last");
		scanner.close();
	}
}