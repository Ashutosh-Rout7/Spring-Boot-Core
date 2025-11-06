package in.sp.main;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Loggingdem1Application 
{

	public static void main(String[] args) 
	{
		SpringApplication.run(Loggingdem1Application.class, args);
		
		//no need to set class path:
		//we can also do with getting logger object:
		 
		/*Logger logger=LoggerFactory.getLogger(Loggingdem1Application .class);
		   logger.info("this is info message");
		   logger.debug("this is debug message");
		   logger.warn("this is warn message");
		   */
	}

}
