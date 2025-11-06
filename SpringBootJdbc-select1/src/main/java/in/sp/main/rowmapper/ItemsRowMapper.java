package in.sp.main.rowmapper;
import in.sp.main.beans.items;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
public class ItemsRowMapper implements RowMapper<items>  //pass (items) bean class
{
	  //callback method calls automatically according to our no of rows.(3 times call)
	@Override
	public items mapRow(ResultSet rs, int rowNum) throws SQLException   
	{
		//now get the values from db:
		String item_id1=rs.getNString("item_id");
		String item_name1=rs.getString("item_name");
		String item_price1=rs.getString("item_price");
		
		//now map with java objects:
		items item=new items();
		  item.setItemid(item_id1);
		  item.setItemname(item_name1);
		  item.setItemprice(item_price1);
		  
		return item;
	}
	

}
