package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.dao.DbConnection;

@SpringBootApplication
public class ConnectionPool1Application 
{

	public static void main(String[] args) 
	{
		ApplicationContext context=SpringApplication.run(ConnectionPool1Application.class, args);
		DbConnection  dc=context.getBean(DbConnection .class);
		  dc.getconnection();
	}

}
