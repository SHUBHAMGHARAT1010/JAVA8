
package consumer_interface;

import java.util.function.BiConsumer;

public class ChaningBiConsumer {

	public static void main(String[] args) {

		BiConsumer<String, Integer> printer = (key, value) -> System.out.println(key + " : " + (value+1));

		BiConsumer<String, Integer> doublePrinter = (key, value) -> System.out.println(key + " : " + value * 10);

		BiConsumer<String, Integer> composed = printer.andThen(doublePrinter);

		composed.accept("Score", 1000);

	}
}
