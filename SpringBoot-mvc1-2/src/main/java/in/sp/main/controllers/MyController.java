package in.sp.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController
{
	@PostMapping("/submitform")
	public String handleform(@RequestParam("name1") String myname,Model mod)  //we can also use 
	{
		System.out.println(myname);
		mod.addAttribute("model_name",myname);
		return "profile";  //this is dynamic page(thymeleaf page) for print the name
	}

}
