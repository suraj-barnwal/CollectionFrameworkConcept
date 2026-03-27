package collectionFramework;

/* List : It is a interface which is used to add multiple elements into a single variable.
 * Properties : Duplicates allowed
 * 				Ordered Collection (Index based)
 * 				Mostly Used ArrayList */

/* Types of List : In Java, the primary list implementations are ArrayList, LinkedList, and Vector.
 * 		ArrayList is backed by a dynamic array and provides fast random access with O(1) time complexity
 * 		but insertions and deletions in the middle are costly due to shifting.
 * 
 *  	LinkedList is based on a doubly linked list, which makes insertions and deletions efficient, especially 
 *  	at the beginning or when node reference is known, but random access is slow with O(n) complexity.
 *  
 *  	Vector is similar to ArrayList but is synchronized, making it thread-safe. However, due to its
 *  	performance overhead, it is considered legacy and generally avoided in modern
 *  	applications
 *  
 *  	In Practice, ArrayList is the default choice, LinkedList is used for frequent structural
 *  	modifications, and Vector is rarely used.
 *  
 *  
Iterable : It is a top level interface in Java and method is iterator<T>, iterator(), next(), hasNext() that why we use for each loop here.
   ↑
Collection : 
   ↑
List (interface)
   ↑
   ├── ArrayList
   ├── LinkedList
   ├── Vector
   │      ↑
   │   Stack (A data structure which follow last in first out (LIFO) principle. ( jo element last me add hoga, wahi pehle niklega.
 *  
 *  IN HINDI
 *  
 *  In Java, main List implementations are ArrayList, LinkedList, and Vector.

	ArrayList internally dynamic array use karta hai, isliye elements ko index se access karna fast hota hai. 
	But agar beech me insert ya delete karein, to elements shift hote hain, isliye wo slow hota hai.

	LinkedList nodes pe based hoti hai, isliye insert aur delete operations fast hote hain, especially
	starting ya middle me. But kisi bhi element ko access karne ke liye traverse karna padta hai, isliye 
	wo slow hota hai.

	Vector bhi ArrayList jaisa hi hai, but wo synchronized hota hai, matlab thread-safe hai. Lekin is wajah 
	se wo slow ho jata hai, isliye aaj kal use nahi karte.

	Generally, hum ArrayList use karte hain, LinkedList specific cases me use hoti hai, aur Vector avoid kiya
	jata hai.
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;

class ArrayListPractice {
	
	List<Integer> list1 = new ArrayList<>();
	
	public void basicCommands() {
		
		// Add
		list1.add(3);
		list1.add(4);
		list1.add(6);
		list1.add(9);
		list1.add(11);
		list1.add(23);
		list1.add(36);
		list1.add(18);
		System.out.println("Using add method : "+list1);
		
		// Insert at index
		list1.add(2,7);
		System.out.println("Using insert at index : "+list1);
		
		// Get
		System.out.println("Using get method : "+list1.get(2));
		
		// Update
		list1.set(2, 33);
		System.out.println("Using get method : "+list1);
		
		// Remove
		list1.remove(1);  // by index
		System.out.println("Using by index : "+list1);
		list1.remove(Integer.valueOf(33));  // by value
		System.out.println("Using by value : "+list1);
		
		// Size
		System.out.println("Size of the list : "+list1.size());
		
		// Contains
		System.out.println("Show by boolean for the value contains : "+list1.contains(23));

	}
	public void ListLoops() {
		
		// For loop
		System.out.println("Using for loop");
		for(int i=0;i<list1.size();i++) {
			System.out.println(list1.get(i));
		}
		// For-Each
		System.out.println("Using for each");
		for(int num: list1) {
			System.out.println(num);
		}
		// Iterator
		System.out.println("Using Iterator");
		Iterator<Integer> it = list1.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
	public void evenNumber() {
		
		// For loop
		System.out.println("Using for loop");
		for(int i=0;i<list1.size();i++) {
			int num = list1.get(i);
			if(num%2==0) {
				System.out.println(num);
			}
		}
		// For Each
		System.out.println("Using for each");
		for(int num: list1) {
			if(num%2==0) {
				System.out.println(num);
			}
		}
		// Iterator
		System.out.println("Using Iterator");
		Iterator<Integer> it = list1.iterator();
		while(it.hasNext()) {
			int num = it.next();
			if(num%2==0) {
				System.out.println(num);
			}
		}
	}
	public void addition() {
		
		// For loop
		System.out.println("Using for loop");
		int sum =0;
		for(int i=0;i<list1.size();i++) {
			sum=sum+list1.get(i);
		}
		System.out.println(sum);
		
		// For Each
		System.out.println("Using for each");
		int sum1 = 0;
		for(int num1: list1) {
			sum1=sum1+num1;
		}
		System.out.println(sum1);
		
		// Using Iterator
		System.out.println("Using Iterator");
		Iterator<Integer> it = list1.iterator();
		int sum2 = 0;
		while(it.hasNext()) {
			sum2=sum2+it.next();
		}
		System.out.println(sum2);
	}
	public void reverseList() {
		
		// Reverse list1
		Collections.reverse(list1);
		System.out.println(list1);
		
		// Max/Min
		int max = Collections.max(list1);
		int min = Collections.min(list1);
		System.out.println("Max : "+max+" Min : "+min);
		
		//Sort List
		Collections.sort(list1); // ascending
		System.out.println("Ascending : "+list1);
		Collections.sort(list1, Collections.reverseOrder()); // descending
		System.out.println("Descending : "+list1);
		
		// Remove Duplicates
		list1.add(3);
		list1.add(18);
		list1.add(23);
		System.out.println("Updated list : "+list1);		
		Set<Integer> set = new HashSet<>(list1);
		list1 = new ArrayList<>(set);
		System.out.println("After deleting duplicates : "+list1);
		
		// Search Elements
		if(list1.contains(20)) {
			System.out.println("Found");
		}
		else {
			System.out.println("Not Found");
		}
	}
}
class LinkedListPractice{
	
	List<Integer> list2 = new LinkedList<>();
	public void basicCommandsL() {
		
		// Add
		list2.add(10);
		list2.add(35);
		list2.add(23);
		list2.add(13);
		list2.add(56);
		list2.add(43);
		list2.add(55);
		System.out.println(list2);
		
		// Remove
		list2.remove(2);
		list2.removeFirst();
		list2.removeLast();
		System.out.println("After removing first and last element : "+list2);
		
		// get (Indexing)
		System.out.println("Indexing : "+list2.get(2));
		System.out.println("Indexing First element : "+list2.getFirst());
		System.out.println("Indexing Last Element : "+list2.getLast());
	}
}
/* Vector : A dynamic array just like ArrayList but thread safe (synchronized).
 * 			Size dynamically increases
 * 			Safe in multiple threads
 * 			Lock in every operations 
 */
@SuppressWarnings("unused")
class VectorPractice{
	
	List<Integer> list3 = new Vector<>();
	public void basicCommandsV() {
		list3.add(10);
		list3.add(34);
		list3.add(45);
		list3.add(23);
		list3.add(67);
		list3.add(89);
		list3.add(56);
		System.out.println(list3);
		
		// Remove
		list3.remove(2);
		list3.removeFirst();
		list3.removeLast();
		System.out.println("After removing first and last element : "+list3);
		
		// get (Indexing)
		System.out.println("Indexing : "+list3.get(2));
		System.out.println("Indexing First element : "+list3.getFirst());
		System.out.println("Indexing Last Element : "+list3.getLast());
		
		// Modern alternatives better than Vector
		List<Integer> list = Collections.synchronizedList(new ArrayList<>());
		CopyOnWriteArrayList<Integer> list3 = new CopyOnWriteArrayList<>();
		
		System.out.println("------------------Stack------------------");
		Stack<Integer> st = new Stack<>();
		
		// push (insert)
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(5);
		st.push(15);
		st.push(25);
		System.out.println("Using stack : "+st);
		
		// Last Element
		System.out.println("Top : "+st.peek());
		
		// pop (remove) remove last element
		System.out.println("remove : "+st.pop());
		System.out.println("After removing last element : "+st);
	}
}
public class ListDefinition{	
	public static void main(String[] args) {
		ArrayListPractice ob = new ArrayListPractice();
		System.out.println("-------------------Array List---------------------");
		ob.basicCommands();
		System.out.println("----------------------------------------");
		ob.ListLoops();
		System.out.println("----------------------------------------");
		ob.evenNumber();
		System.out.println("----------------------------------------");
		ob.addition();
		System.out.println("----------------------------------------");
		ob.reverseList();
		LinkedListPractice ob1 = new LinkedListPractice();
		System.out.println("-------------------Linked List---------------------");
		ob1.basicCommandsL();
		VectorPractice ob3 = new VectorPractice();
		System.out.println("-------------------Vector---------------------");
		ob3.basicCommandsV();
	}
}
