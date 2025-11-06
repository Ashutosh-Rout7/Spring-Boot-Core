package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository    
public class UpdateDemo 
{
	@Autowired    
	private JdbcTemplate jt;
  public void updateoperation()
  {
	  String item_id1="101";
	  String item_price1="4200";
	  try 
	  {
		  String sql_query="update items set item_price=? where item_id=?";
			 int count= jt.update(sql_query,item_price1,item_id1);
			   if(count>0)
			   {
				   System.out.println("items updated");
			   }
			   else {
				   System.out.println("failed");
			   }
	  } 
	  catch (Exception e) 
	  {
		e.printStackTrace();
	  }
	  
  }
}

