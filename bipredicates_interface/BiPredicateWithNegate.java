package bipredicates_interface;

import java.util.function.BiPredicate;

public class BiPredicateWithNegate {

	public static void main(String[] args) {

		BiPredicate<String, String> checkEquals = (str1, str2) -> str1.equals(str2);

		BiPredicate<String, String> notEqual = checkEquals.negate();

		System.out.println(notEqual.test("Shubham", "Shubham"));
	}
}
