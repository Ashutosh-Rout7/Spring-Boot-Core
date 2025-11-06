package in.sp.main;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Task1
{
	public static void main(String[] args)
	{
		//calculate time before execution of foor loop:
		long starttime= System.currentTimeMillis();   //print time as milli second
		for(int i=1;i<=1000;i++)
		{
			System.out.println(i);
		}
		
		long endtime= System.currentTimeMillis();
		 double timetaken=endtime-starttime;
		  //  System.out.println(timetaken/1000.0);
		 
		 Logger logger=Logger.getLogger(Task1.class.getName());
		    logger.log(Level.INFO,"time taken by appliocation is :"+timetaken+" sec");
		    		
		   
	}

}
