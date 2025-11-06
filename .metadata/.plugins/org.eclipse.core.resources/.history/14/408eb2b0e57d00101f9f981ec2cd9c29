package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.InsertDemo;

@SpringBootApplication
public class SpringBootJdbcInsertApplication {

	public static void main(String[] args)
	{
	  ApplicationContext context=SpringApplication.run(SpringBootJdbcInsertApplication.class, args);
	  InsertDemo is= context.getBean(InsertDemo.class); 
	     is.insertoperation();
	}

}
