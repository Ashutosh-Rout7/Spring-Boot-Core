package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.entity.student;
import in.sp.main.repository.DbOperation;

@SpringBootApplication
public class SpringbootJpaApplication 
{
	public static void main(String[] args) 
	{
		ApplicationContext context=SpringApplication.run(SpringbootJpaApplication.class, args);
		DbOperation dao= context.getBean(DbOperation.class); 
		
		   student std=new student();
		      std.setId(101);
		      std.setName("rahul-prasad");
		       std.setRollno(023);
		       std.setMarks(78.5f);
		   dao.addstudent(std);
	}

}
