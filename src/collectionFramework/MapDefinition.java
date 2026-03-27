package collectionFramework;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/* Map : Map comes under Map hierarchy have root interface Map. Child interface sortedMap, navigableMap.
 *		 Child classes are TreeMap, HashMap, LinkedHashMap, HashTable
 * 		
 * Map (root interface)
  ↑
  ├── SortedMap (interface)
  │      ↑
  │   NavigableMap (interface)
  │          ↑
  │       TreeMap (class)
  │
  ├── HashMap (class)
  │      ↑
  │   LinkedHashMap (class)
  │
  └── HashTable (class)
 * 
 * SortedMap : Keys are sorted
 * NavigableMap : Advance version of SortedMap (Methods are higherKey, lowerKey)
 * 
 * HashMap : Fast, No Order, One null key allowed
 * LinkedHashMap : Maintain insertion order
 * TreeMap : Sorted Order, No null key, Slow (O(log n))
 */
class HashMapPractice{
	
	Map<Integer, String> map1 = new HashMap<>();
	
	public void basicCommandsH() {
		
		// Add (put)
		map1.put(23, "Mobile");
		map1.put(24, "Laptop");
		map1.put(25, "Television");
		map1.put(26, "SmartPhone");
		map1.put(27, "Speaker");
		map1.put(28, "EarPhone");
		map1.put(23, "EarPods"); // Duplicate Key
		map1.put(29, "Laptop"); // Duplicate Value
		
		System.out.println(map1);
		
		// Get
		System.out.println("Get Value (27) : "+map1.get(27));
		
		// Remove
		map1.remove(27);
		System.out.println("After remove : "+map1);
		
		// Contains
		System.out.println("Contains key 28 : "+ map1.containsKey(28));
		System.out.println("Contains value Television : "+ map1.containsValue("Television"));
		
		// Size
		System.out.println("Size : "+ map1.size());
	}
	public void mapLoops() {
		
		// Using KeySet()
		System.out.println("Using KeySet()");
		for(Integer key: map1.keySet()) {
			System.out.println(key+" -> "+map1.get(key));
		}
		// Using values()
		System.out.println("Using values()");
		for(String val: map1.values()) {
			System.out.println(val);
		}
		// Using entrySet()
		System.out.println("Using entrySet()");
		for(Map.Entry<Integer, String> entry1: map1.entrySet()) {
			System.out.println(entry1.getKey()+" -> "+entry1.getValue());
		}
		// Using Iterator
		System.out.println("Using Iterator");
		Iterator<Map.Entry<Integer, String>> it1 = map1.entrySet().iterator();
		while(it1.hasNext()) {
			Map.Entry<Integer, String> mp = it1.next();
			System.out.println(mp.getKey()+" -> "+mp.getValue());
		}
	}
}
class LinkedHashMapPractice{
	
	Map<Integer, String> map2 = new LinkedHashMap<>();
	
	public void basicCommandsL() {
		
		// Add
		map2.put(301, "Suraj");
		map2.put(302, "Akshay");
		map2.put(303, "Deepak");
		map2.put(304, "Ravi");
		map2.put(305, "Ritik");
		map2.put(306, "Vijay");
		map2.put(307, "Arun");
		map2.put(301, "Aman");   // Overwrite key
		map2.put(309, "Vineet");
		
		System.out.println("Insertion order maintained : "+map2);
		
		// Get
		System.out.println("Get value (302) : "+ map2.get(302));
		
		// Remove
		map2.remove(303);
		System.out.println("After remove : "+ map2);
		
		// Contains
		System.out.println("Contains key 304 : "+ map2.containsKey(304));
		System.out.println("Contains value Aman : "+ map2.containsValue("Aman"));
	}
	
	public void loopsLHM() {
		
		// EntrySet
		System.out.println("Usint EntrySet");
		for(Map.Entry<Integer, String> entry2: map2.entrySet()) {
			System.out.println(entry2.getKey()+" -> "+entry2.getValue());
		}
		// Using KeySet()
		System.out.println("Using KeySet");
		for(Integer key: map2.keySet()) {
			System.out.println(key+" -> "+map2.get(key));
		}
		// Using Values()
		System.out.println("Using Values()");
		for(String value: map2.values()) {
			System.out.println(value);
		}
		// Using Iterator
		System.out.println("Using Iterator");
		Iterator<Map.Entry<Integer, String>> entry3 = map2.entrySet().iterator();
		while(entry3.hasNext()) {
			Map.Entry<Integer, String> mp3 = entry3.next();
			System.out.println(mp3.getKey()+" -> "+mp3.getValue());
		}
	}
}
class TreeMapPractice{
	
	Map<Integer, String> map3 = new TreeMap<>(Map.of(1,"Laptop",2,"Mobile",3,"Watch",4,"Earphone",5,"Remote",6,"Television"));
	public void baiscCommandsT() {
		System.out.println(map3);
		
		// Get
        System.out.println("Get value (1): " + map3.get(1));
        
        // Remove
        map3.remove(104);
        System.out.println("After remove: " + map3);

        // First & Last Key
        System.out.println("First Key: " + ((TreeMap<Integer,String>)map3).firstKey());
        System.out.println("Last Key: " + ((TreeMap<Integer,String>)map3).lastKey());
    
	}
	public void TreeMapLoopsT() {
		
		// Using EntrySet()
		System.out.println("Using entrySet()");
		for(Map.Entry<Integer, String> entry : map3.entrySet()) {
			System.out.println(entry.getKey()+" -> "+entry.getValue());
		}
		// Using KeySet()
		System.out.println("Using KeySet()");
		for(Integer key: map3.keySet()) {
			System.out.println(key+" -> "+map3.get(key));
		}
		// Using value()
		System.out.println("Using Value()");
		for(String value4: map3.values()) {
			System.out.println(value4);
		}
		// Using Iterator
		System.out.println("Using Iterator");
		Iterator<Map.Entry<Integer, String>> it5 = map3.entrySet().iterator();
		while(it5.hasNext()) {
			Map.Entry<Integer, String> ent = it5.next();
			System.out.println(ent.getKey()+" -> "+ent.getValue());
		}
	}
	
}
public class MapDefinition {
	public static void main(String[] args) {
		System.out.println("------------HashMap------------");
		HashMapPractice ob = new HashMapPractice();
		ob.basicCommandsH();
		System.out.println("----------Loops-------------");
		ob.mapLoops();
		
		System.out.println("------------LinkedHashMap--------------");
		LinkedHashMapPractice ob1 = new LinkedHashMapPractice();
		ob1.basicCommandsL();
		System.out.println("-----------Loops-------------");
		ob1.loopsLHM();
		
		System.out.println("----------TreeMap--------");
		TreeMapPractice ob2 = new TreeMapPractice();
		ob2.baiscCommandsT();
		ob2.TreeMapLoopsT();
	}
}
