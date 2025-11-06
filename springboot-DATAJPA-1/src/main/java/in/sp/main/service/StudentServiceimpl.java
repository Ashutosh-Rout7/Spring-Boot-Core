package in.sp.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.student;
import in.sp.main.repository.StudentRepository;

@Service
public class StudentServiceimpl implements StudentService
{
	//get StudentRepository reference:
	@Autowired
	private StudentRepository stdr;
	@Override
	public boolean addstudent(student std) 
	{
		try 
		{
			stdr.save(std);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return false;
	}

}
