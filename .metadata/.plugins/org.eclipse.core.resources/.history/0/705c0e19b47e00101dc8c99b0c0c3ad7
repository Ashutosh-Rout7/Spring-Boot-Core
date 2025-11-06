package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InsertDemo 
{
	@Autowired
	private JdbcTemplate jt;
	public void insertoperation()
	{
		String sql_query1 = "insert into items values('101','shirt','299')";
		String sql_query2 = "insert into items values('102','pant','399')";
		String sql_query3 = "insert into items values('103','t-shirt','499')";
		String sql_query4 = "insert into items values('104','banian','599')";
		
		  int[] my_items= jt.batchUpdate(sql_query1,sql_query2,sql_query3,sql_query4);
		     for(int i:my_items)
		     {
		    	 System.out.println(i);
		     }
		  
	}

}
