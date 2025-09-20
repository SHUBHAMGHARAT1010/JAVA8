package optional;

import java.util.Optional;

public class OptionalWithIsPresent {

	public static void main(String[] args) {
		Optional<String> optional = Optional.ofNullable(null);

		if (optional.isPresent())
			System.out.println(optional.get());

		optional.ifPresent(num -> System.out.println(num));// null

		optional.ifPresentOrElse(num -> System.out.println(num),
				() -> System.out.println("No Such element is present."));

	}
}
