package Programs.W3source;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

import org.testng.annotations.Test;

public class StringProblems {

	@Test
	public void reverseString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the string ");
		String str = sc.next();
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);

		}
		System.out.println("Reverse String is " + rev);
	}

	@Test
	public void palindromeString() {
		String str = "coc";
		String rev = "";
		for (int i = str.length() - 1; i >= 0; i--) {
			rev = rev + str.charAt(i);

		}
		if (rev.equals(str)) {
			System.out.println("String is palindrome");
		} else {
			System.out.println("String is not palindrome");
		}
	}

	@Test
	public void removeSpecial() {
		String str = "welcome@#$12";
		str = str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(str);
	}

	@Test
	public void removeSpaces() {
		String str = "Adit ya ma n";
		str = str.replaceAll("\\s", "");
		System.out.println(str);
	}

	@Test
	public void characterOccurance() {
		String str = "selenium";
		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			int c = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					c++;
				}
			}
			System.out.println("Character occurance" + ch[i] + c);
		}

	}

	@Test
	public void CharacterCount() {

		String s = "Program";
		char[] ch = s.toCharArray();

		System.out.println("Character Occurrences:");
		for (int i = 0; i < ch.length; i++) {

			int c = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					c++;

				}
			}
			System.out.println(ch[i] + " : " + c);
		}
	}

	@Test
	public void wordsCount() {
		String str = "this is my name ";
		String[] s = str.split(" ");
		System.out.println("number of words is " + s.length);
	}

	@Test
	public void nonRepeatedCharacter() {
		String str = "Programming";
		char[] ch = str.toCharArray();
		for (int i = 0; i < ch.length; i++) {
			for (int j = i + 1; j < ch.length; j++) {
				if (!(ch[i] == ch[j])) {

				}
			}
			System.out.println("Non reapeated character is" + ch[i]);
		}
	}

	@Test
	public void reverseEachWord() {
		String str = "this is devesh";
		String[] name = str.split(" ");
		System.out.println(str);
		String str1 = "";
		for (int i = name[0].length() - 1; i >= 0; i--) {
			str1 = str1 + name[0].charAt(i);
		}

		String str2 = "";
		for (int j = name[1].length() - 1; j >= 0; j--) {
			str2 = str2 + name[1].charAt(j);

		}

		String str3 = "";
		for (int k = name[2].length() - 1; k >= 0; k--) {
			str3 = str3 + name[2].charAt(k);
		}

		System.out.println(str1 + " " + str2 + " " + str3);
	}

	@Test
	public void sortString() {
		String str = "selenium";
		char[] ch = str.toCharArray();
		Arrays.sort(ch);
		String sorted = new String(ch);
		System.out.println("sorted String is " + sorted);
	}

	@Test
	public void AnagramCheck() {
		String s1 = "welcome";
		String s2 = "Program";
		char[] ch1 = s1.toCharArray();
		char[] ch2 = s2.toCharArray();
		if (s1.length() != s2.length()) {
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			Arrays.equals(ch1, ch2);
			if (s1 == s2 == true) {
				System.out.println("true");
			} else
				System.out.println("false");
		}
	}

	@Test
	public void RemoveDuplicates() {
		String str = "Programming";
		HashSet<Character> unique = new HashSet<>();
		StringBuilder result = new StringBuilder();
		for (char c : str.toCharArray()) {
			if (unique.add(c)) {
				result.append(c);
			}
		}
		result.toString();
		System.out.println(result);
	}

}
