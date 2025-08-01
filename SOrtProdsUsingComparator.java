package collectionspack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SOrtProdsUsingComparator  {
	
	public static void main(String[] args) {
		ProductClass p1 = new ProductClass(100, "Dell", 49000f, true);
		ProductClass p2 = new ProductClass(10, "Lenovo", 59000.85f, true);
		ProductClass p3 = new ProductClass(50, "Accer", 2999.55f, true);
		List<ProductClass> products = new ArrayList<>(Arrays.asList(p1, p2, p3));
		
		Collections.sort(products, new SorttUsingPrice());
		System.out.println(products);
		Collections.sort(products, new SortUsingProductNames());
		System.out.println(products);
	}
}
