package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InsertDemo
{
	@Autowired
	private NamedParameterJdbcTemplate njt;          
	  public void insertoperation()
	  {
		//use:
		  //we can also use beanpropertysqlparametersource
		  MapSqlParameterSource params=new MapSqlParameterSource();
		   params.addValue("item_id1", "202");          //we can also use method chanining .
		   params.addValue("item_name1", "iphone");
		   params.addValue("item_price1", "80k");
		    String sql_query="insert into items values(:item_id1,:item_name1,:item_price1)";
		    
		 int count= njt.update(sql_query,params);
		   if(count>0)
		   {
			   System.out.println("success");
		   }
		   else {
			   System.out.println("failed");
		   }
				
	  }

}
