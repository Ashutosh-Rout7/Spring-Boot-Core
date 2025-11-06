package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.UpdateDemo;

@SpringBootApplication
public class SpringBootJdbcUpdateApplication 
{

	public static void main(String[] args)
	{
	  ApplicationContext context=SpringApplication.run(SpringBootJdbcUpdateApplication.class, args);
	  UpdateDemo ud= context.getBean(UpdateDemo.class); 
	     ud.updateoperation();
	}

}
