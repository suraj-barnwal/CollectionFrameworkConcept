package collectionFramework;


/* 			Conversion				Method
 * 
 * 			String -> Array			Split()
 * 			String -> Char[]		toCharArray()
 * 			Array -> String			join()
 * 			char[] -> String		new String() 
 * 
 * 		String -> Array : Split() / toCharArray()
 * 		Array -> String : String.join() / new String()
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

class ArrayStringConversion{
	
	public void StringToArray() {
		
		String CommaStr = "s,e,l,e,n,i,u,m,";
		String SpaceStr = "s e l e n i u m";
		String WordStr = "Selenium";
		String QuotedStr = "\"j\",\"a\",\"v\",\"a\",\"p\"";
		
		// Comma String
		String[] arrCS = CommaStr.split(",");
		System.out.println("Comma String : "+Arrays.toString(arrCS));
		
		// Space String
		String[] arrSS = SpaceStr.split(" ");
		System.out.println("Space String : "+Arrays.toString(arrSS));
		
		// Word String
		char[] arrWS = WordStr.toCharArray();
		System.out.println("Word String : "+Arrays.toString(arrWS));
		
		// Word String
		String[] arrWS1 = WordStr.split("");
		System.out.println("Word Using Split : "+Arrays.toString(arrWS1));
		
		// Quoted String
		String[] arrQS = QuotedStr.split(",");
		System.out.println("Quoted String : "+Arrays.toString(arrQS));
	}
	
	public void ArrayToString() {
		
		String[] arr10 = {"s","u","r","a","j"};
		char[] arr11 = {'s','u','r','a','j'};
		
		// Join without Separator
		String str10 = String.join("", arr10);
		System.out.println("Join Without Separator : "+str10);
		
		// Join with Comma
		String str11 = String.join(",", arr10);
		System.out.println("Join With Comma : "+str11);
		
		// Char[] To String
		String str12 = new String(arr11);
		System.out.println("Char to String : "+str12);
	}
	
	public void IntegerStringInt() {
		
		String str13 = "10,20,30,40,50,60";
		
		String[] temp = str13.split(",");
		int[] arr15 = new int[temp.length];
		
		for(int i=0;i<temp.length;i++) {
			arr15[i] = Integer.parseInt(temp[i]);
		}
		System.out.println("Integer-String to int[] : "+Arrays.toString(arr15));
		
	}
	public void IntToString() {
		
		int[] arr16 = {10,20,30,40,50,60,70};
		String str17 = Arrays.toString(arr16);
		System.out.println("Int to String : "+str17);
	}
	
}
class CollectionConversion{
	String commaString = "A,u,t,o,m,a,t,i,o,n";
	String wordString = "Automation";
	String quoteString = "\"s\",\"u\",\"r\",\"a\",\"j\"";
	
	public void ListConversion() {
		
		// clean quoteString
		quoteString = quoteString.replace("\"", "");
		System.out.println("After replacing forward slash : "+quoteString);
		
		System.out.println("-----------------------------------");
		System.out.println("-------------ArrayList-------------");
		
		// Comma String
		List<String> al1 = new ArrayList<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+al1);
		
		// word String
		List<String> al2 = new ArrayList<>();
		for(char ch :wordString.toCharArray()) {
			al2.add(String.valueOf(ch));
		}
		System.out.println("Word String : "+al2);
		
		// quoted String
		List<String> al3 = new ArrayList<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quoted String : "+al3);
		
		
		System.out.println("-----------------------------------");
		System.out.println("-------------LinkedList------------");
		
		// Comma String
		List<String> ll1 = new LinkedList<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+ll1);
		
		// Word String
		List<String> ll2 = new LinkedList<>();
		for(char ch2 :wordString.toCharArray()) {
			ll2.add(String.valueOf(ch2));
		}
		System.out.println("Word String : "+ll2);
		
		// Quote String
		List<String> ll3 = new LinkedList<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quoted String : "+ll3);
		
		System.out.println("-----------------------------------");
		System.out.println("-------------Vector------------");
		
		// Comma String
		List<String> v1 = new Vector<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+v1);
		
		// Word String
		List<String> v2 = new Vector<>();
		for(char ch3 :wordString.toCharArray()) {
			v2.add(String.valueOf(ch3));
		}
		System.out.println("Word String : "+v2);
		
		// Quote String
		List<String> v3 = new Vector<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quote String : "+v3);
	}
	public void setConversion() {
		
		System.out.println("-----------------------------------");
		System.out.println("-------------HashSet------------");
		
		// Comma String
		Set<String> hs1 = new HashSet<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+hs1);
		
		// Word String
		Set<String> hs2 = new HashSet<>();
		for(char chhs:wordString.toCharArray()) {
			hs2.add(String.valueOf(chhs));
		}
		System.out.println("Word String : "+hs2);
		
		// Quote String
		Set<String> hs3 = new HashSet<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quote String : "+hs3);
		
		System.out.println("--------------------------------------");
		System.out.println("-------------LinkedHashSet------------");
		
		// Comma String
		Set<String> lhs1 = new LinkedHashSet<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+lhs1);
		
		// Word String
		Set<String> lhs2 = new LinkedHashSet<>();
		for(char chlhs:wordString.toCharArray()) {
			lhs2.add(String.valueOf(chlhs));
		}
		System.out.println("Word String : "+lhs2);
		
		// Quote String
		Set<String> lhs3 = new LinkedHashSet<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quote String : "+lhs3);
		
		System.out.println("--------------------------------------");
		System.out.println("-------------TreeSet------------");
		
		// Comma String
		Set<String> ts1 = new TreeSet<>(Arrays.asList(commaString.split(",")));
		System.out.println("Comma String : "+ts1);
		
		// Word String
		Set<String> ts2 = new TreeSet<>();
		for(char chts:wordString.toCharArray()) {
			ts2.add(String.valueOf(chts));
		}
		System.out.println("Word String : "+ts2);
		
		// Quote String
		Set<String> ts3 = new TreeSet<>(Arrays.asList(quoteString.split(",")));
		System.out.println("Quote String : "+ts3);
	}
	
	public void mapConversion() {
		
		System.out.println("-----------------------------------");
		System.out.println("-------------HashMap------------");
		
		// Comma String
		Map<Integer, String> hm1 = new HashMap<>();
		String[] arr1 = commaString.split(",");
		for(int i=0;i<arr1.length;i++) {
			hm1.put(i, arr1[i]);
		}
		System.out.println("Comma String : "+hm1);
		
		// Word String
		Map<Integer, Character> hm2 = new HashMap<>();
		for(int i=0;i<wordString.length();i++) {
			hm2.put(i, wordString.charAt(i));
		}
		System.out.println("Word String : "+hm2);
		
		// Quote String
		Map<Integer, String> hm3 = new HashMap<>();
		String[] arr3 = quoteString.split(",");
		for(int i=0;i<arr3.length;i++) {
			hm3.put(i, arr3[i]);
		}
		System.out.println("Quoted String : "+hm3);
		
		System.out.println("-----------------------------------");
		System.out.println("-------------LinkedHashMap------------");
		
		// Comma String
		String[] arr4 = commaString.split(",");
		Map<Integer, String> lhm1 = new LinkedHashMap<>();
		for(int i=0;i<arr4.length;i++) {
			lhm1.put(i, arr4[i]);
		}
		System.out.println("Comma String : "+lhm1);
		
		// Word String
		Map<Integer, Character> lhm2 = new LinkedHashMap<>();
		for(int i=0;i<wordString.length();i++) {
			lhm2.put(i, wordString.charAt(i));
		}
		System.out.println("Word String : "+lhm2);
		
		// Quote String
		String[] arr5 = quoteString.split(",");
		Map<Integer, String> lhm3 = new LinkedHashMap<>();
		for(int i=0;i<arr5.length;i++) {
			lhm3.put(i, arr5[i]);
		}
		System.out.println("Quote String : "+lhm3);
		
		System.out.println("-----------------------------------");
		System.out.println("-------------TreeMap------------");
		
		// Comma String
		Map<Integer, String> tm1 = new TreeMap<>();
		String[] arr6 = commaString.split(",");
		for(int i=0;i<arr6.length;i++) {
			tm1.put(i, arr6[i]);
		}
		System.out.println("Comma String : " + tm1);
		
		// Word String
		Map<Integer, Character> tm2 = new TreeMap<>();
		for(int i=0;i<wordString.length();i++) {
			tm2.put(i, wordString.charAt(i));
		}
		System.out.println("Word String : "+tm2);
		
		// Quote String
		String[] arr7 = quoteString.split(",");
		Map<Integer, String> tm3 = new TreeMap<>();
		for(int i=0;i<arr7.length;i++) {
			tm3.put(i, arr7[i]);
		}
		System.out.println("Quote String : "+tm3);
	}
	
}
public class ConversionString {
	public static void main(String[] args) {
		
		System.out.println("------------ArrayString Conversion-----------");
		ArrayStringConversion ob1 = new ArrayStringConversion();
		ob1.StringToArray();
		System.out.println("-----------ArrayToString---------------");
		ob1.ArrayToString();
		ob1.IntegerStringInt();
		ob1.IntToString();
		
		System.out.println("                                                ");
		System.out.println("-----------------------------------------------");
		System.out.println("------------Collection Conversion--------------");
		CollectionConversion ob = new CollectionConversion();
		ob.ListConversion();
		ob.setConversion();
		ob.mapConversion();
	}
}
