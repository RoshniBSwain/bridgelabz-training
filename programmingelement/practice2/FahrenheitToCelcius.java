import java.util.Scanner;
public class FahrenheitToCelcius{
    public static void main(String[] args){
	    Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the temperature in fahrenheit: ");
		double temp=scanner.nextDouble();
		double celcius=(temp-32)*5.0/9;
		System.out.println("The" +temp+ " fahrenheit is" +celcius+ " celcius");
		scanner.close();
	}
}