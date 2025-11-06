package in.sp.main.service;

import java.util.List;
import java.util.Optional;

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
	public List<Student> getallstddetailsservice() 
	{ 
		return stdr.findAll();
	}

	@Override
	public Optional<Student> getstdbyrollnoservice(int rollno) 
	{
		return stdr.findByRollno(rollno);
	}

}
