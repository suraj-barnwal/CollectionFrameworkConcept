package collectionFramework;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/* Java Collection Framework consist two hierarchies
 * 		1. Collection Hierarchy : Root interface (Collection) child Interface(List, Set, Queue)
 * 		2. Map Hierarchy : Root Interface (Map)
 * 
 * Set is an interface in Java Collection Framework that does not allow duplicate elements.
 * 	
 * Set interface does not allow duplicates or we can say collection of unique elements.
   HashSet provides fastest performance, LinkedHashSet maintains insertion order, and
   TreeSet maintains sorted order using a Red-Black tree
 
 
Iterable
   ↑
Collection
   ↑
Set (interface)
   ↑
   ├── HashSet (class)
   │      ↑
   │   LinkedHashSet (class)
   │
   ├── SortedSet (interface) (Maintain elements in sorted order, parent of treeSet)
   │      ↑
   │   NavigableSet (interface) (Advanced version of SortedSet, Methods: higher(), lower(), ceiling(), floor().
   │          ↑
   │       TreeSet (class)
   │
   └── EnumSet (class) (Special set for enum types : very fast and only for enum values)
   
 * HashSet : Most commonly used implementation
 * 			 Uses hashing (internally HashMap)
 * 			 Does not maintain order
 * 			 Allows one null and O(1) average time complexity
 * 		Use Case : Fast operations, order not required
 * 
 * LinkedHashSet : Maintain insertion order
 * 				   Extends HashSet and allows one null
 * 				   Internally uses LinkedList + Hashing
 * 		Use Case : When order + performance both required
 * 
 * TreeSet : Sorted set implementation
 * 			 Implements NavigableSet and does not allow null
 * 			 Uses Red-Black Tree
 * 			 O(log n) time complexity
 * 		Use Case : When sorted data required  
 */
class HashSetDefinition{
	// Unordered collection of unique elements
	Set<Integer> st = new HashSet<>();
	
	public void basicCommands() {
		
		// add elements
		st.add(10);
		st.add(20);
		st.add(30);
		st.add(40);
		st.add(5);
		st.add(15);
		st.add(20);
		st.add(25);
		st.add(20);
		st.add(35);
		st.add(40);
		st.add(10);
		st.add(45);
		System.out.println("Raw set : "+st);
		
		// Remove Element
		st.remove(10);
		System.out.println("After removing element : "+st);
		
		// Contains
		System.out.println("Element is available or not : "+st.contains(20));
		
		// size
		System.out.println("Size of the set : "+st.size());
		
		// clear elements
		st.clear();
		System.out.println("After using clear method : "+st);
		
		st.add(10);
		st.add(20);
		st.add(30);
		st.add(40);
		st.add(5);
		st.add(15);
		st.add(20);
		st.add(25);
		st.add(20);
		st.add(35);
		st.add(40);
		st.add(10);
		st.add(45);
		System.out.println("Updated set : "+st);
	}
	public void selLoops() {
		
		// For-Each
		for(int number:st) {
			System.out.println(number);
		}
		// Iterator
		Iterator<Integer> it2 = st.iterator();
		while(it2.hasNext()) {
			System.out.println(it2.next());
		}
		// Even Numbers
		System.out.println("Even Numbers");
		for(int numbers:st) {
			if(numbers%2==0) {
				System.out.println(numbers);
			}
		}
		// Addition
		int sum4 = 0;
		for(int numb: st) {
			sum4=sum4+numb;
		}
		System.out.println("Sum : "+sum4);
	}
	public void setOperations() {
		Set<Integer> st1 = new HashSet<>(Arrays.asList(105,256,245,785,965,741,589,652));
		System.out.println("st1: "+st1);
		
		// Union
		st.addAll(st1);
		System.out.println("st : "+st);
		
		// Intersection
		Set<Integer> st2 = new HashSet<>(Arrays.asList(8965,2145,3256,7854,7236,7148,1596,9651));
		st1.retainAll(st2);
		System.out.println("Intersection : "+st1);
	}
}
class LinkedHashSetPractice{
	
	Set<Integer> set3 = new LinkedHashSet<>();
	
	public void basicCommandsL() {
		set3.add(10);
		set3.add(20);
		set3.add(30);
		set3.add(40);
		set3.add(50);
		set3.add(60);
		set3.add(70);
		set3.add(80);
		
		System.out.println("Insertion Order Maintainded : "+set3);
	}
}
class TreeSetPracticeT{
	
	Set<Integer> set4 = new TreeSet<>();
	
	public void basicCommandsT() {
		
		set4.add(101);
		set4.add(148);
		set4.add(158);
		set4.add(114);
		set4.add(125);
		set4.add(163);
		set4.add(101);
		set4.add(195);
		set4.add(185);
		
		System.out.println("Sorted set : "+set4);
	}
}

public class SetDefinition {
	public static void main(String[] args) {
		System.out.println("--------------------HashSet---------------------");
		HashSetDefinition ob = new HashSetDefinition();
		ob.basicCommands();
		System.out.println("------------------Set Loops--------------------");
		ob.selLoops();
		ob.setOperations();
		
		System.out.println("--------------LinkedHashSet---------------");
		LinkedHashSetPractice ob1 = new LinkedHashSetPractice();
		ob1.basicCommandsL();
		
		System.out.println("-------------TreeSet----------------");
		TreeSetPracticeT ob2 = new TreeSetPracticeT();
		ob2.basicCommandsT();
	}
}
