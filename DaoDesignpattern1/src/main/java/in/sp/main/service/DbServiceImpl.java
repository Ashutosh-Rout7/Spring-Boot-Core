package in.sp.main.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.sp.main.dao.CrudOperations;

@Service
public class DbServiceImpl implements DbService
{
	@Autowired
   private CrudOperations crd;    //for executing dao crud methods.
	@Override
	public boolean insertservice(String item_id, String item_name, String item_price) 
	{
		boolean status=crd.insertvalues(item_id, item_name, item_price);  //call dao method
		return status;
	}
	
	

}
