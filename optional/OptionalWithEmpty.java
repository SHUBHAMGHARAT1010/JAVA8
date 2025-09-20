package optional;

import java.util.Optional;

public class OptionalWithEmpty {

	public static void main(String[] args) {
		Optional<Number> opt = Optional.empty();

		System.out.println(opt);// Optional.empty.

	}
}
