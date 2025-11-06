package in.sp.main.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController 
{
	@GetMapping("/strpg")
   public String openarrpg()
   {
	   return "string-page";
   }
   
	@GetMapping("arrpg")
   public String openstrpg( Model model)
   {
		int[] marks_array= {70,40,20,10,90};
		  model.addAttribute("mod_arr",marks_array);
		  return "array-page";
   }
}
