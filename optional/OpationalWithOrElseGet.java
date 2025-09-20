package optional;

import java.util.Optional;

public class OpationalWithOrElseGet {

	static String message = "No Such Element found.";

	public static void main(String[] args) {
		
		Optional<String> optional = Optional.ofNullable(null);
		
		System.out.println(optional.orElseGet(() ->  message ));
	}
}
