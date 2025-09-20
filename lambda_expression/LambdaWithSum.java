package lambda_expression;

import java.util.function.BiFunction;

public class LambdaWithSum {

	
	public static void main(String[] args) {
		
		BiFunction<Integer, Integer, String> result=(a,b)->String.valueOf(a+b);
		
		System.out.println("Result : "+result.apply(10, 20));
	}
}
