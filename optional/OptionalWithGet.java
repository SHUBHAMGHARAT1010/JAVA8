package optional;

import java.util.Optional;

public class OptionalWithGet {

	public static void main(String[] args) {
		
		Optional<String> optional = Optional.ofNullable("");
		System.out.println(optional.get());
	}
}
