package optional;

import java.util.Optional;

class NoElement extends RuntimeException {

	NoElement(String message) {
		super(message);
	}

	public NoElement() {
		// TODO Auto-generated constructor stub
	}

}

public class OptionalWithOrElseThrow {

	public static void main(String[] args) {

		Optional<String> optional = Optional.ofNullable(null);

		System.out.println(optional.orElseThrow(() -> new NoElement("No Element.")));
	}
}
