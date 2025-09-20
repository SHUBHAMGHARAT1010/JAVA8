package lambda_expression;

public class ConvertAnonymousIntoLambda {

	public static void main(String[] args) {
		
		Runnable runAnonymous= new  Runnable() {
			public void run() {
			System.out.println("Running from the anonymous.");	
			}
		};
		
		runAnonymous.run();
		Runnable runLambda= ()-> System.out.println("Running from the Lambda.");
		runLambda.run();
	}
}
