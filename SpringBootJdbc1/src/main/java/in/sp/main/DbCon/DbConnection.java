package in.sp.main.DbCon;

import java.sql.Connection;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DbConnection
{
	@Autowired   //bcz it automatically configured
	private DataSource datasource;      //we can aslo get datasource using jdbctemplate
	
	public void checkdbconnection()
	{
		try (
				Connection con=datasource.getConnection();  //then no need to close
				
			)
		{		
			 if(con !=null)
			 {
				 System.out.println("connection creatyed successfully");
			 }
			 else 
			 {
				 System.out.println("connection failed");
			 }
		} 
		catch (Exception e)
		{
		  e.printStackTrace();
		}
		
	}

}
