package collectionspack;

import java.util.Comparator;

public class SortUsingProductNames implements Comparator<ProductClass> {
	public int compare(ProductClass p1, ProductClass p2) {
		return p1.productName.compareTo(p2.productName);
	}
}
