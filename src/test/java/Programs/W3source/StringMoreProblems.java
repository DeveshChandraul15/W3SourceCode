package Programs.W3source;

import java.util.Arrays;

import org.testng.annotations.Test;

public class StringMoreProblems {
	/*
	 * @Test public void removeCharacter() { StringBuilder str=new
	 * StringBuilder("programming"); int pos=5; str.deleteCharAt(pos);
	 * System.out.println(str); }
	 */
	/*
	 * @Test public void occuranceofCharacter() { String str="welcome"; char ch='e';
	 * int count=0; for(int i=0;i<str.length();i++) { if(str.charAt(i)==ch) {
	 * count++; } } System.out.println("Character count "+ count);
	 * 
	 * }
	 */
	@Test
	public void occuranceDuplicate() {
		String str="devesh";
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			int count=1;
			for(int j=i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
				}
			}
			System.out.println("occurance of character of"  + " "+  ch[i]  +  " " +count);
		}
	}
	@Test
	public void anagram() {
		String s1="welcome";
		String s2="come";
		char[] ch1=s1.toCharArray();
		char[] ch2=s2.toCharArray();
		if((s1.length()!=s2.length())) {
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			Arrays.equals(ch1, ch2);
			if(s1==s2==true) {
				System.out.println("yes anagram");
			}else {
				System.out.println("not anagram");
			}
			
		}
	}
	@Test
	public void palindrome() {
		String str="Ramen";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		if (rev.equals(str)) {
			System.out.println("String is palindrome");
			
		}else {
			System.out.println("String is not palindrome");
		}
	}
	@Test
	public void vowel() {
		char ch='a';
		if(ch=='a'&&ch=='e'&&ch=='i'&&ch=='o'&&ch=='u') {
			System.out.println("character is vowel");
		}else {
			System.out.println("Character is consonant");
		}
	}
	@Test
	public void replacespace() {
		String str="Rahu  l";
		str=str.replaceAll(" ", "e");
	}
	@Test
	public void lowerToUpper() {
		String str="this is my name";
		str=str.toUpperCase();
		System.out.println(str);
	}
	@Test
	public void lowercaseVowelToupper() {
		String str="SeLeNium";
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if (ch[i] == 'a' || ch[i] == 'e' || 
			        ch[i] == 'i' || ch[i] == 'o' || 
			        ch[i] == 'u') 
			    {
			      char c = Character.toUpperCase(ch[i]);
			      ch[i] = c;
			    }
			  }
			  for(char c : ch)
			    System.out.print(c);
		}
	@Test
	public void repeatedCharacter() {
		String s="programming";
		StringBuilder sb=new StringBuilder(s.length());
		boolean[] seen=new boolean[256];
		for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

             
            if (!seen[c]) {
                sb.append(c);
                seen[c] = true;
            }
        }
		System.out.println(sb.toString());
	}
	@Test
	public void CalSumString() {
		String str="ab12de45";
		int sum=0;
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			if(ch[i]>=0&& ch[i]<=9) {
				sum=sum+ch[i];
			}
		}
		System.out.println("Sum of integer"+ " "+ sum);
	}
	}


