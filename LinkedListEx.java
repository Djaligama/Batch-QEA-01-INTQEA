package collectionspack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

public class LinkedListEx {
	public static void main(String[] args) {
		Set<Integer> linkedList = new HashSet<>(); //nfbdshjgfsdj2525
		linkedList.add(10);
		linkedList.add(20);
		linkedList.add(50);
//		Iterator<Integer> it = linkedList.iterator();
		List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
		ListIterator<Integer> it = list.listIterator(list.size());
		while(it.hasPrevious()) {
			System.out.println(it.previous());
		}
	}
}
