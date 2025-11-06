package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.SelectDemo;

@SpringBootApplication
public class SpringBootJdbcSelect1Application
{
	public static void main(String[] args) 
	{
	  ApplicationContext context=SpringApplication.run(SpringBootJdbcSelect1Application.class, args);
	  SelectDemo sd= context.getBean(SelectDemo.class);
	    sd.selectoperation();
	}

}
