package in.sp.main.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;

@Service
public class StudentServiceimpl implements StudentService
{
	@Autowired
	private StudentRepository stdr;

	@Override
	public Student addstddetails(Student std) 
	{	
		return stdr.save(std);
	}

	@Override
	public List<Student> getstddetails() 
	{	    
		return stdr.findAll();
	}

	@Override
	public Student getstddetailsbyrollno(int rollno)
	{
		return stdr. findByRollno(rollno);
	}

	

}