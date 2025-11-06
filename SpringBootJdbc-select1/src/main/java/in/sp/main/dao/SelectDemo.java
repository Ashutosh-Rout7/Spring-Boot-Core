package in.sp.main.dao;
import in.sp.main.beans.items;
import in.sp.main.rowmapper.ItemsRowMapper;

import java.util.List;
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
		String sql_query="select * from items";
		//rowmapper is a interface -->we create a userdefined class who implements it:(and also create a bean class)
		List<items> items_list=jt.query(sql_query, new ItemsRowMapper());
		
		for(items mylist:items_list)
		{
			System.out.println(mylist.getItemid()); 
			System.out.println(mylist.getItemname()); 
			System.out.println(mylist.getItemprice()); 
		}
		 
	}

}
