package in.sp.main.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MyController 
{

/*	@GetMapping("/getresult/{rollno1}")
	public String getstdresult(@PathVariable int rollno1)
	{
		   System.out.println("Roll no:"+rollno1);
          //first provide rollno from postman(or from frontend),
		      //then get result from database a/c & return the result:
		      
			   return "60.5";   
	}
	*/
	@GetMapping("/getresult/{rollno1}")
	public String getstdresult(@PathVariable("rollno1") int myrollno)
	{
		   System.out.println("Roll no:"+myrollno);
			 return "40.5";   
	}
}
