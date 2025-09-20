package optional;

import java.util.Optional;

public class OptionalWithOfNullable {

	public static void main(String[] args) {
		
		Optional<String> optional= Optional.ofNullable("Shubham");
		
		System.out.println(optional);
	}
}
