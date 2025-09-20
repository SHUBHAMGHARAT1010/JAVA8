package bifunction_interface;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.BiFunction;

public class BiFunctionExample {

	public static int process(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {

		BiFunction<Integer, Integer, Integer> result = BiFunctionExample::process;

		List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);

		ListIterator<Integer> listIter = list.listIterator();

		while (listIter.hasNext()) {

			Integer first = listIter.next();
			if (listIter.hasNext()) {

				Integer second = listIter.next();

				System.out.println(result.apply(first, second));
			} else {
				System.out.println(result.apply(first, first));
			}

		}
	}
}
