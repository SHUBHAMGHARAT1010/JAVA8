package predicate_interface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateWithTestMethod {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);

		Predicate<Integer> isEven = num -> num % 2 == 0;

		for (Integer num : numbers) {

			boolean result = isEven.test(num);
			if (result) {
				System.out.println(num + " is the even number.");
			} else
				System.out.println(num + " is not the even number.");
		}

		numbers = numbers.stream().filter(isEven).collect(Collectors.toList());

		System.out.println(numbers);

	}

}
