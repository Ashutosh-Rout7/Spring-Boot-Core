package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.InsertDemo;

@SpringBootApplication
public class Batchupdatesdemo1Application
{
	public static void main(String[] args)
	{
	  ApplicationContext context=SpringApplication.run(Batchupdatesdemo1Application.class, args);
	  InsertDemo is= context.getBean(InsertDemo.class);
		  is.insertoperation();
	}

}
