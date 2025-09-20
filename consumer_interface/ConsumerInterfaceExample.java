package consumer_interface;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.List;

public interface ConsumerInterfaceExample {

	Consumer<List<Integer>> listCon = str -> {

		str.forEach(System.out::println);
	};

	Consumer<List<Integer>> andthen = str -> {

		for (Integer i : str) {

			System.out.println(i * 100);
		}
	};

	public static void main(String[] args) {

		listCon.andThen(andthen).accept(Arrays.asList(10, 20, 30, 40, 50));

	}

}
