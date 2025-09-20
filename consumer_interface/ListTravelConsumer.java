package consumer_interface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ListTravelConsumer {

	
	public static void main(String[] args) {
		
		Consumer<String> list = str->System.out.println(str);
		
		List<String> ls= Arrays.asList("Shubham","Krushna","Vikki");
		
		ls.forEach(list);
	}
}
