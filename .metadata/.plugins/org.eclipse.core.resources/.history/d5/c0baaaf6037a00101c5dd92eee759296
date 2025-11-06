package in.sp.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.config.Configurator;

public class Mainapp1
{
   
    private static final Logger logger = LogManager.getLogger(Mainapp1.class);

    public static void main(String[] args) 
    {
    	Configurator.initialize(null, "src/in/sp/resources/log4j2.properties");

    	
    	System.out.println("-----------appliocation started----------");
        logger.fatal("This is a FATAL message ");
        logger.error("this is error messge");
        logger.warn("this is warning message");
        logger.info("this is info message");
        System.out.println("-----------appliocation closed----------");
    }
}
