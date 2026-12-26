import java.util.Scanner;
public class AthleteRun{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter length of side1 in meter: ");
		double side1=scanner.nextDouble();
		System.out.println("Enter length of side2 in meter: ");
		double side2=scanner.nextDouble();
		System.out.println("Enter length of side3 in meter: ");
		double side3=scanner.nextDouble();
		double perimeter=side1+side2+side3;
		int rounds=(int)(5000/perimeter);
		System.out.println("The athlete needs to run " +rounds +" rounds");
		scanner.close();
	}
}