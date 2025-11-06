package in.sp.main;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.LogManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//slf4j with java logging
public class Mainapp1 
{
	public static void main(String[] args) throws SecurityException, IOException 
	{
		System.out.println("application started");
		
		//System.out.println(System.getProperty("user.dir"));
		//provide fully qualified name.
		InputStream is=new FileInputStream("E:\\SPRING-BOOT1\\slf4jdemo2javaloggingapi1\\src\\in\\sp\\resources\\javaloggingapi.properties");
		
		LogManager.getLogManager().readConfiguration(is);
		Logger logger= LoggerFactory.getLogger( Mainapp1.class);		
		 logger.error("this is error message....");
		 logger.warn("this is warn message");
		 logger.info("this is info message");  //here default is info so debug is lower level,no print
		 logger.debug("this is debug message");
			System.out.println("application finished");
	}

}
//we can also use properties file with it.
