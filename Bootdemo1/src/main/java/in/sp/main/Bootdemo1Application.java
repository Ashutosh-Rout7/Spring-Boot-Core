package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.beans.student;

@SpringBootApplication
public class Bootdemo1Application {

	public static void main(String[] args) 
	{
	  ApplicationContext context=SpringApplication.run(Bootdemo1Application.class, args);
	  student std= context.getBean(student.class);
	      std.displaystd();
		   
		  
	}

}
