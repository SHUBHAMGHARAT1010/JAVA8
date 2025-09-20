package predicate_interface;

import java.util.function.Predicate;

public class PredicateTestWithOr {

	public static void main(String[] args) {

		Predicate<String> startWith = str -> str.startsWith("S");
		Predicate<String> endWith = str -> str.endsWith("I");

		Predicate<String> compose = startWith.or(endWith);

		System.out.println(compose.test("Shubham"));
		System.out.println(compose.test("ShubhamI"));
		System.out.println(compose.test("sShubham"));
	}
}
