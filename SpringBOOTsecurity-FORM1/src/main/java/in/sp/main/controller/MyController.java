package in.sp.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody   //bcz of no view page
public class MyController 
{
	@GetMapping("/guest")
	public String openguestpage()
	{
		return "this is guest page";
	}
	@GetMapping("/admin")
	public String openadminpage()
	{
		return "this is admin page";
	}

}

