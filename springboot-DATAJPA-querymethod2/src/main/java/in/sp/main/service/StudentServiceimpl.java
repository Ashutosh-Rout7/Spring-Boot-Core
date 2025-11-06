package in.sp.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.student;
import in.sp.main.repository.StrudentRepository;

@Service
public class StudentServiceimpl implements StudentService
{
	@Autowired
  private StrudentRepository stdr;
	@Override
	public student getstddetailsbyrollno(int rollno)
	{
	   ;
	     
		return stdr.getStudentByRollno(rollno);
	}

}
