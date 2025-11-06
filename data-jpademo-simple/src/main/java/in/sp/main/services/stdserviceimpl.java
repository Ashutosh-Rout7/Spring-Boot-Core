package in.sp.main.services;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.sp.main.entity.student;
import in.sp.main.repository.StdRepository;

@Service
public class stdserviceimpl implements stdservice
{
	@Autowired
	private StdRepository repo;
	
	@Override
	public boolean addstd(student std)
	{
		try {
			repo.save(std);
			return true;
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}

	@Override
	public student getstd(int id)
	{

     Optional<student> op_data= repo.findById(id);
		return op_data.orElse(null);
	}

}
