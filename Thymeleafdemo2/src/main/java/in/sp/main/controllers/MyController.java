
package in.sp.main.controllers;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController 
{
    @GetMapping("/ifdemo")
    public String ifDemo(Model model)
    {
        boolean isadmin = false; // or true
        model.addAttribute("modadmin", isadmin); // ✅ match with HTML variable
         
        return "profile"; // profile.html will be rendered
    }
    
    @GetMapping("/unlessdemo")
    public String unlessdemo(Model model)
    {
        boolean isadmin = false;
        model.addAttribute("modadmin", isadmin);

        return "unless-page"; // unless-page.html load hoga
    }
    
    @GetMapping("/switchdemo")
    public String switchdem(Model model)
    {
    	String day="monday";
    	model.addAttribute("mod_day",day);
    	return "switch-page";
    }
    @GetMapping("/eachdemo")
    public String eacdem(Model model)
    {
    	List<String> list=new ArrayList<>();
    	  list.add("apple");
    	  list.add("orange");
    	  list.add("banana");
    	  list.add("coconout");
    	  
    	  model.addAttribute("mod_list",list);
    	return "each-page";
    }

}
