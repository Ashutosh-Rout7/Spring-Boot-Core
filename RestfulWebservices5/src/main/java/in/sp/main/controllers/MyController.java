package in.sp.main.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entity.User;
@RestController
public class MyController 
{
	//we send the data from postman in form of json:
	@GetMapping("/getuser")
  public User getRawdata(@RequestBody User user) 
  {
	  return user ;  //we can return anything a/c to our requirement
  }
  

}
