package in.sp.main.service;
import java.util.List;

import in.sp.main.entity.Student;

public interface StudentService
{
	public Student addstddetails(Student std);
	public List<Student> getstddetails();
	public Student getstddetailsbyrollno(int rollno);

}
