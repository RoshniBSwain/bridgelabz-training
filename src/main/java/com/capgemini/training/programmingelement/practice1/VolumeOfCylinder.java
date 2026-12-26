import java.util.Scanner;
public class VolumeOfCylinder{
    public static void main(String [] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the radius of the circle: ");
		double radius=scanner.nextDouble();
		System.out.println("Enter the height of the circle: ");
        double height=scanner.nextDouble();	
        double volume=22.0/7*radius*radius*height;
        System.out.println("Volume of the cylinder is: " +volume);	
		scanner.close();
    }
}	