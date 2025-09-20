package predicate_interface;

import java.util.function.Predicate;

public class PredicateTest {

	public static void main(String[] args) {
		
		
		Predicate<String> process= str-> str.isBlank();
		
		Predicate<String> pre= str-> str.isEmpty();
		
		System.out.println(process.test(" "));
		System.out.println(pre.test(" "));
	}
}
