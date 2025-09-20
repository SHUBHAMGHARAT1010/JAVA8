package predicate_interface;

import java.util.function.Predicate;

public class PredicateWithIsEqual {

	public static void main(String[] args) {
		
		
		Predicate<String> check=Predicate.isEqual("Hello");
		
		System.out.println(check.test("hello"));
	
	}
}
