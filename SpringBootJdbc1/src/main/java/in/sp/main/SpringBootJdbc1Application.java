package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.DbCon.DbConnection;

@SpringBootApplication
public class SpringBootJdbc1Application
{

	public static void main(String[] args) 
	{
	  ApplicationContext context=SpringApplication.run(SpringBootJdbc1Application.class, args);
	  DbConnection dbobj=context.getBean(DbConnection.class);
	     dbobj.checkdbconnection();
		  
	}

}
