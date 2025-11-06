package in.sp.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Loggingdem3Log4jApplication
{
	public static void main(String[] args)
	{
		SpringApplication.run(Loggingdem3Log4jApplication.class, args);
		Logger logger= LogManager.getLogger(Loggingdem3Log4jApplication.class);
		  logger.debug("this is debug message");
		  logger.warn("this is warn message");
		  logger.info("this is info message");
		  logger.error("this is error message");
	}

}
