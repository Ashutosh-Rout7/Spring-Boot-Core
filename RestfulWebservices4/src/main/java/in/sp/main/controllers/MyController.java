package in.sp.main.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MyController 
{
	//we send the data in form of text:
	@GetMapping("/processtext")
  public String getRawdata(@RequestBody String rawtext)
  {
	  return "Raw Text:"+rawtext;
  }
  

}
