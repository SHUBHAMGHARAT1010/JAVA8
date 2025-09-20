package consumer_interface;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BiConsumerExample {

	public static void main(String[] args) {

		Map<String, Integer> map = new HashMap<>();

		map.put("Shubham", 100000002);
		map.put("Vikki", 200000002);
		map.put("Krushna", 300002);
		map.put("Lokesh", 10001);

		map.forEach((key, value) -> System.out.println(key + " : " + value));
	}
}
