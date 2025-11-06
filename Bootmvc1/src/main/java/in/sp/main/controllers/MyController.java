package in.sp.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class MyController
{
	@GetMapping("/login")
  public String myhello()
  {  
	  return "login";
  }
	@PostMapping("/profile")
	public String myprofile(Model model,HttpServletRequest req)
	{   
		String name1=req.getParameter("name1");
		String rollno1=req.getParameter("rollno1");
		String email1=req.getParameter("email1");
		String pass1=req.getParameter("pass1");
		String phno1=req.getParameter("phno1");
		String city1=req.getParameter("city1");
		
		model.addAttribute("mod_name1",name1);
		model.addAttribute("mod_rollno1",rollno1);
		model.addAttribute("mod_email1",email1);
		model.addAttribute("mod_pass1",pass1);
		model.addAttribute("mod_phno1",phno1);
		model.addAttribute("mod_city1",city1);
				  		   
		return "profile";
	}
}
