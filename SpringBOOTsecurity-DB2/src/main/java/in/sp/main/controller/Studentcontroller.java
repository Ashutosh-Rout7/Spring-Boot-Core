package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;

//here login url is default by spring security.
@Controller
public class Studentcontroller 
{
	@Autowired
	private StudentRepository stdrepository;
	
	@Autowired
	private PasswordEncoder passencoder;
	
	@GetMapping("/")
	public String openindexpg()
	{
		return "index";
	}
    
	@GetMapping("/register")
	public String openregisterpg()
	{
		return "register";
	}
	
	@PostMapping("/regform")
	public String submitregform(@ModelAttribute Student std,Model model)   //automatically form value in serted in object
	{
		try
		{
			std.setPassword(passencoder.encode(std.getPassword())); //first get normal password and encrypt then stotre again std
			
			stdrepository.save(std);  //save inside db
			model.addAttribute("mod_success","student registered successfully");
		} 
		catch (Exception e) 
		{
			model.addAttribute("mod_failed","student registered failed");
			e.printStackTrace();
		}
		return "register";
	}
	
	@GetMapping("/profile")
	public String openprofilepg()
	{
		
		return "profile";
	}
}
