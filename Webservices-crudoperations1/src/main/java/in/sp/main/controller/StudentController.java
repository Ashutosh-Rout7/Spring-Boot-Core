package in.sp.main.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entity.Student;
import in.sp.main.service.StudentService;

@RestController
public class StudentController
{
	@Autowired
	private StudentService stdservice;
	
	@PostMapping("/student")
   public Student addstudentdatails(@RequestBody Student std)    //by using json we get student object
   {
		
	   return stdservice.addstddetails(std);
   }
	@GetMapping("/student")
	public List<Student> getallstudent()
	{
		return stdservice.getstddetails();
	}
	@GetMapping("/student/{rollno}")
	public Student getstudentdetailsbyrollno(@PathVariable int rollno)
	{
		return stdservice.getstddetailsbyrollno(rollno);
	}
}
