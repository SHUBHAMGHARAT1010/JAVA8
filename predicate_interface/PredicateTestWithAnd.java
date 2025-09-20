package predicate_interface;

import java.util.function.Predicate;

public class PredicateTestWithAnd {

	public static void main(String[] args) {

		Predicate<Integer> IsPositive = num -> {
			boolean result = num > 0;
			if (result)
				System.out.println("Its positive");
			else
				System.out.println("Negative number");

			return result;
		};

		Predicate<Integer> isEven = num -> {

			boolean result = num % 2 == 0;

			if (result)
				System.out.println("It is even number.");
			else
				System.out.println("It is an odd number.");
			return result;
		};

		Predicate<Integer> checkInstance= num ->num instanceof Integer;
		

		Predicate<Integer> compose = IsPositive.and(isEven);

		System.out.println(compose.test(-1001));
	}
}
