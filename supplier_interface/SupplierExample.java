package supplier_interface;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierExample {

	public static void main(String[] args) {

		Random random = new Random();

		Supplier<Integer> randomSupplier = () -> random.nextInt(100);
		for (int i = 0; i < 70; i++) {
			System.out.println(randomSupplier.get());
		}
	}
}
