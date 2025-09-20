package lambda_expression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Logger;

import app_logger_logger.AppLogger;

public class LambdaWithComparatorInterface {

	private static final Logger log= AppLogger.getLogger(LambdaExpressionExample.class);
	
	public static void main(String[] args) {
		
		log.info("Main thread started.");
		
		List<String> list= Arrays.asList("Beed","Puuuuuuune","Latur","Jalna","Mumbai","Lonavala");	
		log.info("City : "+list.toString());
		
		list.sort((s1,s2) -> s1.length()-s2.length());		
		log.info("Sorted city : "+list.toString());
		
		log.info("Main thread ended.");
	}
}

