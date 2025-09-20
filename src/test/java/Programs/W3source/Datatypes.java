package Programs.W3source;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Datatypes {

	@Test
	public void tempConverter() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Input a degree in Fahrenheit: ");
		double fahrenheit = sc.nextDouble();

		double celsius = ((5 * (fahrenheit - 32.0)) / 9.0);
		System.out.println(fahrenheit + " degree Fahrenheit is equal to " + celsius + " in Celsius");
	}

	@Test
	public void sumofDigits() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int num = sc.nextInt();
		int sum = 0;
		int rem = 0;
		while (num > 0) {
			rem = num % 10;
			sum = sum + rem;
			num = num / 10;
		}
		System.out.println("Sum of Digits" + " " + sum);

	}
	@Test
	public void convertMintoYears() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Minutes");
		int min=sc.nextInt();
		int minutesInYear = 60 * 24 * 365;
		long years = (long) (min / minutesInYear);
		int days=(min / 60 / 24) % 365;
		System.out.println(years+"Number of Days"+days);

	}
	@Test
	public void SpeedConverter(){
		int meter=2500;
		int hours=5;
		int min=56;
		int sec=23;
		long mps=2500/21383;
		System.out.println(mps);
		double kmph=2.5/5.9396;
		System.out.println(kmph);
		double mph=1.553760/5.9396;
		System.out.println(mph);
	}
}
