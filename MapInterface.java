package collectionspack;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapInterface {
	public static void main(String[] args) {
		Map<Integer, String> hashMap = new HashMap<>();
		hashMap.put(100, "Mishra");
		hashMap.put(200, "Nishant");    
		hashMap.put(300, "Deepanshu");
		hashMap.put(400, "Deepanshu");
		hashMap.put(null, null);
		hashMap.put(500, null);
		hashMap.remove(null);
		
		
//		for (Map.Entry<Integer, String> i : hashMap.entrySet()) {
//			System.out.println(i);
//		}
		
//		for (String i : hashMap.values()) {
//			System.out.println(i);
//		}
		
		linkedHashMap();
		treeMap();
	}
	
	static void linkedHashMap() {
		Map<String, String> linkedHashMap = new LinkedHashMap<>();
		linkedHashMap.put("xyz", "XYZ");
		linkedHashMap.put("abc", "ABC");
//		System.out.println(linkedHashMap);	
	}
	
	static void treeMap() {
		Map<Integer, Integer> treeMapValues = new TreeMap<>();
		treeMapValues.put(21, 200);
		treeMapValues.put(12, 200);
		treeMapValues.put(33, 200);
		treeMapValues.put(44, 200);
		System.out.println(treeMapValues);
	}

}
