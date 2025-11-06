package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository    
public class DeleteDemo 
{
	@Autowired    
	private JdbcTemplate jt;
  public void deleteoperation()
  {
	  String item_id1="101";
	  
	  try 
	  {
		  String sql_query="delete from items where item_id=?";
			 int count= jt.update(sql_query,item_id1);
			   if(count>0)
			   {
				   System.out.println("items deleted");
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

