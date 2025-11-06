package in.sp.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller
//@ResponseBody
@RestController
public class MyController 
{
	@GetMapping("/student")
	public String getuserdata()
	{
		String jsonstr="[\r\n"
				+ "  {\r\n"
				+ "    \"id\": 1,\r\n"
				+ "    \"name\": \"Biki\",\r\n"
				+ "    \"role\": \"Java Developer\"\r\n"
				+ "  },\r\n"
				+ "  {\r\n"
				+ "    \"id\": 2,\r\n"
				+ "    \"name\": \"Ashutosh\",\r\n"
				+ "    \"role\": \"Data Scientist\"\r\n"
				+ "  },\r\n"
				+ "  {\r\n"
				+ "    \"id\": 3,\r\n"
				+ "    \"name\": \"Ravi\",\r\n"
				+ "    \"role\": \"DevOps Engineer\"\r\n"
				+ "  }\r\n"
				+ "]\r\n"
				+ "";
		return jsonstr;
	}

}
