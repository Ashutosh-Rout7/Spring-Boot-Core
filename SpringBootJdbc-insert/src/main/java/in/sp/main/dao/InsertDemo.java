package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository    //we know this class is for db
public class InsertDemo 
{
	@Autowired    //automatically created no config file
	private JdbcTemplate jt;
  public void insertoperation()
  {
	  String item_id1="101";
	  String item_name1="shirt";
	  String item_price1="499";
	  
	  //we use jdbctemplate class and use all crud methods:
	  
	  String sql_query="insert into items values(?,?,?)";
	 int count= jt.update(sql_query,item_id1,item_name1,item_price1);
	   if(count>0)
	   {
		   System.out.println("items inserted");
	   }
	   else {
		   System.out.println("failed");
	   }
  }
}

