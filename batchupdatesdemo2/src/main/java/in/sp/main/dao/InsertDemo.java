package in.sp.main.dao;
import in.sp.main.beans.items;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class InsertDemo 
{
	@Autowired
	private JdbcTemplate jt;
	public void insertoperation()
	{
		//for dynamic values:
		items it1=new items();
		  it1.setItemid("101");
		  it1.setItemname("shirt");
		  it1.setItemprice("200");
		  
		  items it2=new items();
		  it2.setItemid("102");
		  it2.setItemname("pant");		  
		  it2.setItemprice("300");
		  
		  items it3=new items();
		  it3.setItemid("103");
		  it3.setItemname("banian");
		  it3.setItemprice("100");
		  
		  List<items> my_list=new ArrayList<>();
		     my_list.add(it1);
		     my_list.add(it2);
		     my_list.add(it3);
				  
		String sql_query = "insert into items values(?,?,?)";
	
		
		  int[] count= jt.batchUpdate(sql_query,new BatchPreparedStatementSetter()
		  {
			
			@Override
			public void setValues(PreparedStatement ps, int i) throws SQLException
			{
				//write code to inject the values inside sqlqueries:(3 times executes)
                 items item=my_list.get(i);
                   
                 ps.setString(1,item.getItemid());  //start with zero
                 ps.setString(2,item.getItemname());
                 ps.setString(3,item.getItemprice());
			}
			
			@Override
			public int getBatchSize() 
			{
				//return the no of size:
				return my_list.size();
			}
		});
		     for(int i:count)
		     {
		    	 System.out.println(i);
		     }
		  
	}

}
