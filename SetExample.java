package collectionspack;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {
	public static void main(String[] args) {
		Set<Float> unique = new HashSet<>();
		unique.add(10.5f);
		unique.add(1.0f);
		unique.add(5.0f);
//		LinkedHashSetMethod();
//		treeSetMethod();
	}
	
	public static void LinkedHashSetMethod() {
		Set<String> str = new LinkedHashSet<>(); 
		str.add("Boeing");
		str.add("Air bus");
		str.add(null);
		str.add("lockheed martin");
		str.remove(null);
		System.out.println(str);
	}
	
	public static void treeSetMethod() {
		Set<String> ints = new TreeSet<>();
		ints.add("Apple");
		ints.add("WaterMelon");
		ints.add("Banana");
		ints.add("Banana");
	}
}
