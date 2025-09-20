package Programs.W3source;

import java.util.Scanner;

import org.testng.annotations.Test;

public class Conditional {

	@Test
	public void greatInThree() {
		int num1 = 25;
		int num2 = 78;
		int num3 = 87;
		if (num1 > num2 && num1 > num3) {
			System.out.println("The greatest: " + num1);
		} else if (num2 > num1 && num2 > num3) {
			System.out.println("The greatest: " + num2);
		} else {
			System.out.println("The greatest: " + num3);

		}
	}

	@Test
	public void vowelOrCons() {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a character: ");
		char ch = sc.next().charAt(0);

		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
			System.out.println(ch + " is a vowel");
		} else {
			System.out.println(ch + " is a consonant");
		}
	}

	@Test
	public void checkConsant() {
		char ch = 'i';

		switch (ch) {
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
			System.out.print(ch + " is a vowel");
			break;
		default:
			System.out.print(ch + " is a consonant");
		}
	}

	@Test
	public void leapYear() {
		Scanner sc = new Scanner(System.in);
		int year = sc.nextInt();

		if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {

			System.out.println(year + " : Leap Year");
		}

		else {

			System.out.println(year + " : Non - Leap Year");
		}
	}

	@Test
	public void rightAngletriPattern() {
		int k = 1;
		for (int i = 0; i < 4; i++) {

			for (int j = 0; j < 4 - i; j++) {
				System.out.print(k);
				System.out.print("\t");
				k++;

			}
			System.out.println(" ");
		}
	}

}
