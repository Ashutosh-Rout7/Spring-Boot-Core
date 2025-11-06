package in.sp.main.dao;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SelectDemo 
{
	@Autowired
	private JdbcTemplate jt;
	
	public void selectoperation()
	{
		//no need to do any extra bean class:
		String sql_query="select * from items";
		 List<Map<String, Object>> items_list= jt.queryForList(sql_query);
		  System.out.println(items_list);
		  
		  //we can also print using foreach loop.
	}
	
	  

}
