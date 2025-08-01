package collectionspack;

import java.util.List;
import java.util.Vector;

public class VectorEx {
	public static void main(String[] args) {
		List<String> carNames = new Vector<String>();
		carNames.add("BMW");
		carNames.add("BENZ");
		carNames.forEach(i -> System.out.println(i));
	}
}
