package in.sp.main.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController 
{
	@GetMapping("/")
	public String getmessage()
	{
		return "Hello smart programming";  //we return (data)--xml,json, not view page
	}
	@PostMapping("/")
	public String getsecondmsg()
	{
		return "hello ashutosh";
	}

}
