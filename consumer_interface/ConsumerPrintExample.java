package consumer_interface;

import java.util.function.Consumer;
import java.util.Arrays;
import java.util.List;

public class ConsumerPrintExample {

	public static void print(List<String> list) {

		for (String name : list) {
			System.out.println("Hello " + name);
		}
	}

	public static void main(String[] args) {

		Consumer<List<String>> printer = ConsumerPrintExample::print;

		printer.accept(Arrays.asList("Shubham", "Vikki", "Ram"));

	}
}
