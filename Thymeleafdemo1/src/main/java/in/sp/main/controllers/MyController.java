package in.sp.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.sp.main.model.User;

@Controller
public class MyController 
{
	@GetMapping("/varaccess1")
  public String accessvarone(Model mod)
  {
		String name="amit nayak";
		mod.addAttribute("mod_name",name);
		
	  return "access-variable-one";
  }
	
	@GetMapping("/varaccess2")
	public String accessvartwo( Model mod)
	{
		String name="ayush jena";
		String email="ayush@gmail.com";       //we can aslo create form:
		String city="cuttack";
		
		User user=new User();
		  user.setName(name);
		  user.setEmail(email);
		  user.setCity(city);
		
		  mod.addAttribute("mod_user",user);
		return "access-variable-two";
	}
}
