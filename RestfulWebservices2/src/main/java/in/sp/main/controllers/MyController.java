package in.sp.main.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MyController 
{

/*	
	@GetMapping("/getresult")
	public String getstdresult(HttpServletRequest req)
	{
		String rollno=req.getParameter("rollno1");
		   System.out.println("Roll no:"+rollno);
		
		   //get result from database  and return the result
			   return "92.5";   
	}
*/
	@GetMapping("/getresult")
	public String getstdresult(@RequestParam("rollno1") int rollno)
	{
		   System.out.println("Roll no:"+rollno);
		
		   //get result from database  and return the result
			   return "90.5";   
	}
}
