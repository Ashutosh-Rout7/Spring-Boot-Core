package in.sp.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Mycontroller 
{
	@GetMapping("/")
   public String openindexpg()
   {
	   return "index";
   }
	
	@GetMapping("/adminlogin")
	   public String openadminloginpg()
	   {
		   return "admin-login";
	   }

	@GetMapping("/adminprofile")
   public String openadminprofilepg()
   {
	   return "admin-profile";
   }
}
