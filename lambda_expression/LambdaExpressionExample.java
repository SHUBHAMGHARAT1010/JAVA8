package lambda_expression;

import java.util.logging.Logger;
import app_logger_logger.AppLogger;


public class LambdaExpressionExample {

	private final static Logger log= AppLogger.getLogger(LambdaExpressionExample.class);
	
	
	public static void main(String[] args) {
		
		Runnable run=new Runnable() {
			
			public void run() {
				
				log.info("Runing From Anonymous class.");
				log.info("The reference : "+this.getClass().getName());
			}
		};
		
		run.run();
		
		Runnable runLambda = ()-> log.info("Running from the lambda.");
		log.info("The reference from lambda : "+runLambda.getClass().getName());
		
		runLambda.run();
		
		
	}
}
