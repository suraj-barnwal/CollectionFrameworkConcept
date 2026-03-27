package collectionFramework;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class StringPractice{
	
	// Remove duplicate from String
	public void rmvDuplicate() {
		// Type 1
		String str1 = "a,u,t,o,m,a,t,i,o,n";
		Set<String> st1 = new HashSet<>(Arrays.asList(str1.split(",")));
		String result1 = String.join("", st1);
		System.out.println(result1);
		System.out.println("--------------------");
		
		// Type 2
		String str2 = "seleniumjava";
		Set<String> st2 = new HashSet<>();
		for(char ch2:str2.toCharArray()) {
			st2.add(String.valueOf(ch2));
		}
		String result2 = String.join("", st2);
		System.out.println(result2);
	}
}

public class CodingPractice {
	
	public static void main(String[] args) {
		StringPractice ob = new StringPractice();
		ob.rmvDuplicate();
	}
}
