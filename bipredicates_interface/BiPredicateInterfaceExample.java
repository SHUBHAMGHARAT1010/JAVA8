package bipredicates_interface;

import java.util.function.BiPredicate;

public class BiPredicateInterfaceExample {

	public static void main(String[] args) {
		
		BiPredicate<String,String> checkEquals= (str1,str2) -> str1.equals(str1);
		
		System.out.println(checkEquals.test("Shubham","shubham"));
	}
}
  