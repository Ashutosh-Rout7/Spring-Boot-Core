package in.sp.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class mainapp1
{
	public static void main(String[] args) 
	{
		
		System.out.println("application started");
		
		System.setProperty("logback.configurationFile", "in/sp/resources/logback.xml");
		
	      Logger logger=LoggerFactory.getLogger(mainapp1.class);
	      logger.debug("this is debug message");
	      logger.info("this is info message");
	      logger.warn("this is warn message");
	      logger.error("this is error message");
	    System.out.println("application closed");
	}
//we can format it according myself,we use logback here.
}
