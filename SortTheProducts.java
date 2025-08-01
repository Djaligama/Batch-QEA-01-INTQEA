package collectionspack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortTheProducts  {
	public static void main(String[] args) {
		ProductClass p1 = new ProductClass(100, "Dell", 49000f, true);
		ProductClass p2 = new ProductClass(10, "Lenovo", 59000.85f, true);
		ProductClass p3 = new ProductClass(50, "Accer", 2999.55f, true);
		ProductClass p4 = new ProductClass(10, "Lenovo", 59000.85f, false);
		ProductClass p5 = new ProductClass(50, "Accer", 2999.55f, true);
		ProductClass p6 = new ProductClass(50, "Accer", 2999.55f, true);

		List<ProductClass> products = new ArrayList<>(Arrays.asList(p1, p2, p3, p4, p5));
		products.add(p6);
		//System.out.println(products);
//		Collections.sort(products);	
		for (ProductClass p : products) {
			System.out.println(p);
		}
	}
}

// 100 - 10 = 90(+) -> 100 2nd place
