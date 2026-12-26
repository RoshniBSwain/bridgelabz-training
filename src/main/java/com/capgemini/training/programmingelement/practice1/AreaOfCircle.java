import java.util.Scanner;
public class AreaOfCircle{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the radius of the circle: ");
		double radius=scanner.nextDouble(); 
		double area=22.0/7*radius*radius;
		System.out.println("Area of the circle is:" +area);
	}
}		