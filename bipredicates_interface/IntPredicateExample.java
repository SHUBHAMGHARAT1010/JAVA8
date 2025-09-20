package bipredicates_interface;

import java.util.Objects;
import java.util.function.IntPredicate;
import java.util.function.Predicate;

public class IntPredicateExample {

	public static void main(String[] args) {
		IntPredicate isPositive = num -> num > 0;

		IntPredicate isEven = num -> num % 2 == 0;

		IntPredicate check = isPositive.or(isEven);

		System.out.println(check.test(101));

		Predicate<Integer> compose = Predicate.isEqual(101);

		IntPredicate intValue = num -> compose.test(num);

		System.out.println(intValue.test(1011));
		
	}
}
