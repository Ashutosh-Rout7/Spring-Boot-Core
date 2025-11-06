package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.DeleteDemo;

@SpringBootApplication
public class SpringBootJdbcDeleteApplication 
{

	public static void main(String[] args)
	{
	  ApplicationContext context=SpringApplication.run(SpringBootJdbcDeleteApplication.class, args);
	  DeleteDemo dd= context.getBean(DeleteDemo.class); 
	     dd.deleteoperation();
	}

}
