package collectionspack;

public class ProductClass {
	int productId;
	String productName;
	float productRate;
	boolean booleanValue;
	
	public ProductClass(int productId, String productName, float productRate, boolean bValue) {
		this.productId = productId;
		this.productName = productName;
		this.productRate = productRate;
		this.booleanValue = bValue;
	}	
	
//	@Override
//	public int compareTo(ProductClass product) {
////		return Integer.compare(this.productId, product.productId);
////		System.out.println(Boolean.compare(this.booleanValue, product.booleanValue) + " this is returned by boolean");
//		return this.productName.compareTo(product.productName);
//	}

	@Override
	public String toString() {
		return "ProductClass [productId=" + productId + ", productName=" + productName + ", productRate=" + productRate
				+ ", booleanValue=" + booleanValue + "]";
	}
	
}

