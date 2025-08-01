package collectionspack;

import java.util.Comparator;

public class SorttUsingPrice implements Comparator<ProductClass> {
	public int compare(ProductClass p1, ProductClass p2) {
		return Integer.compare(p1.productId, p2.productId);
	}
}
