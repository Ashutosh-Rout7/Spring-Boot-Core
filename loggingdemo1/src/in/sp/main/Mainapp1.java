package in.sp.main;

import java.util.logging.Level;
import java.util.logging.Logger;


public class Mainapp1 
{
	public static void main(String[] args) 
	{
		System.out.println("application started");
		
		Logger logger=Logger.getLogger(Mainapp1.class.getName());
		
		// logger.setLevel(Level.WARNING);  --->print highest level msg
		  logger.log(Level.SEVERE, "server is not responding");
		  logger.log(Level.WARNING, "3 invalid login atempts");
		  logger.log(Level.INFO, "order placed successfully");
		
		System.out.println("application finshed");
	}

}
