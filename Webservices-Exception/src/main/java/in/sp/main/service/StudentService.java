package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import in.sp.main.entity.Student;

public interface StudentService
{
	public List<Student> getallstddetailsservice();
	public Optional<Student> getstdbyrollnoservice(int rollno);

}
