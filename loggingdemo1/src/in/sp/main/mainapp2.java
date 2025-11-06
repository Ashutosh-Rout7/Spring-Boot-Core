package in.sp.main;

import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;


public class mainapp2
{
	public static void main(String[] args) 
	{
		System.out.println("application started");
		
		try 
		{
			FileHandler fil=new FileHandler("d:\\mylogdetails.log");
			 SimpleFormatter sof=new SimpleFormatter();
			   fil.setFormatter(sof);
			 
			Logger logger=Logger.getLogger(mainapp2.class.getName());
			  logger.addHandler(fil);
			  
			  logger.log(Level.SEVERE, "server is not responding");
			  logger.log(Level.WARNING, "3 invalid login atempts");
			  logger.log(Level.INFO, "order placed successfully");
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}
		
		
		
		System.out.println("application finshed");
	}

}
