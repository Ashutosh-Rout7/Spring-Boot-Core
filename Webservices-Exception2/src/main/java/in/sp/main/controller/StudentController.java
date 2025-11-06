package in.sp.main.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entity.Student;
import in.sp.main.exceptions.StudentNotfoundException;
import in.sp.main.service.StudentService;

@RestController
public class StudentController
{
	@Autowired
	private StudentService stdservice;
 
	@GetMapping("/student")
	public List<Student> getallstudentlist()
	{
		//call the serviceimpl method:	 
		return stdservice.getallstddetailsservice();
	}
	
	@GetMapping("/student/{rollno}")
	public ResponseEntity<?> getstudentdetailsbyrollno(@PathVariable int rollno)
	{
	   //use ResponseEntity class for handling exception:

        Optional<Student> optional_std=stdservice.getstdbyrollnoservice(rollno);
          if(optional_std.isPresent())
          {
        	    return new ResponseEntity<>(optional_std.get(), HttpStatus.OK);
          }
          else
          {
        	    //here we dont return we throw exception & handle by using anathor class.
        	    String errormsg="student not found okkkkk";
        	    throw new StudentNotfoundException(errormsg);
          }
	}
}
