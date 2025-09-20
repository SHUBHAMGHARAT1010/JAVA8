package optional;

import java.util.Optional;

public class OptionalWithOrElse {

	static String message = "No such element found.";

	public static void main(String[] args) {

		Optional<String> optional = Optional.ofNullable(null);

		System.out.println(optional.orElse(message));
	}
}
