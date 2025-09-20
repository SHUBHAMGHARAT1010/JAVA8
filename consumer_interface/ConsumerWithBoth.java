package consumer_interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerWithBoth {
	static Consumer<String> str = st -> System.out.println(st);

	static Consumer<String> str1 = s -> System.out.println(s.toUpperCase());

	public static void main(String[] args) {

		List<String> list = Arrays.asList("Shubham", "Vikki", "Krushna");

		Consumer<String> s = str.andThen(str1);
		list.forEach(s);
	}

}
