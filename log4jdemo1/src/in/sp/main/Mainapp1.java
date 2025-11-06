package in.sp.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Mainapp1
{
    // Create Logger instance
    private static final Logger logger = LogManager.getLogger(Mainapp1.class);

    public static void main(String[] args) 
    {
    	Thread.currentThread().setName("ashutosh thread....");
        // Log a fatal message
    	System.out.println("-----------appliocation started----------");
        logger.fatal("This is a FATAL message ");
        logger.error("this is error messge");
        logger.warn("this is warning message");
        logger.info("this is info message");
        System.out.println("-----------appliocation closed----------");
    }
}
