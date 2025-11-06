package in.sp.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Mainapp1 
{
	public static void main(String[] args) 
	{
		System.out.println("application started");
		Logger logger= LoggerFactory.getLogger( Mainapp1.class);
		  
		 logger.error("this is error message....");
		 logger.warn("this is warn message");
		 logger.info("this is info message");  //here default is info so debug is lower level,no print
		 logger.debug("this is debug message");
			System.out.println("application finished");
	}

}
