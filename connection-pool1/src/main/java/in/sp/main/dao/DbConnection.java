package in.sp.main.dao;

import java.sql.Connection;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DbConnection 
{
	@Autowired
	private DataSource ds;
	public void getconnection()
	{
		try (Connection con1=ds.getConnection();
			Connection con2=ds.getConnection();
			Connection con3=ds.getConnection();)
		{
			System.out.println("success");
		} 
		 catch (Exception e)
		{
			e.printStackTrace();
			System.out.println("failed");
		}
	
		
	}

}
