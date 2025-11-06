package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.InsertDemo;

@SpringBootApplication
public class Npjdbctemplate1Application {

	public static void main(String[] args) 
	{
		ApplicationContext context=SpringApplication.run(Npjdbctemplate1Application.class, args);
		InsertDemo isd=context.getBean(InsertDemo.class);
		  isd.insertoperation();
	}

}
