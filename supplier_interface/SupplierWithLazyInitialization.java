package supplier_interface;

import java.util.function.Supplier;

public class SupplierWithLazyInitialization {

	private static Supplier<Double> randomValue = () -> Math.random();

	public static void main(String[] args) {

		System.out.println("Random values : " + randomValue.get());
	}
}
