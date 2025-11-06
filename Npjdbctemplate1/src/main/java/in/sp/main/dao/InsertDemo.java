package in.sp.main.dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InsertDemo
{
	@Autowired
	private NamedParameterJdbcTemplate njt;          
	  public void insertoperation()
	  {
		  Map<String, Object> map=new HashMap<>();
		    map.put("item_id1", "101");
		    map.put("item_name1", "realme");
		    map.put("item_price1", "50k");
		    
		    String sql_query="insert into items values(:item_id1,:item_name1,:item_price1)";
		 int count= njt.update(sql_query,map);
		   if(count>0)
		   {
			   System.out.println("success");
		   }
		   else {
			   System.out.println("failed");
		   }
				
	  }

}
