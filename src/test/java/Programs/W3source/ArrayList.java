package Programs.W3source;

import java.util.HashSet;

import org.testng.annotations.Test;

public class ArrayList {
 @Test
 public void removeDuplicates() {
	 String str="programming";
	 HashSet<Character> hs=new HashSet<>();
	 StringBuilder s= new StringBuilder();
	 for(char ch:str.toCharArray()) {
		 if(hs.add(ch)) {
			 s.append(ch);
		 }
		 
	 }
	 System.out.println(s.toString());
 }
}
