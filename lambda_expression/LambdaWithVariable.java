package lambda_expression;

public class LambdaWithVariable {

	public static void main(String[] args) {
		
		int num=100;
		
		Runnable run= () -> System.out.println(num);
		
		run.run();
		
	}
}
