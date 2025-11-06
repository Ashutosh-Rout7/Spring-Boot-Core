package in.sp.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CrudOperationsImpl implements CrudOperations
{
	@Autowired
      private JdbcTemplate jt;
	@Override
	public boolean insertvalues(String item_id, String item_name, String item_price)
	{
		boolean status=false;	
		String sql_query="insert into items values(?,?,?)";
		int count=jt.update(sql_query,item_id,item_name,item_price); //we can pass by creating object array.
		   if(count>0)
		   {
			   
			   status=true;
		   }
		   else {
			   
			   status=false;
		   }
		return status;
	}
	

}
