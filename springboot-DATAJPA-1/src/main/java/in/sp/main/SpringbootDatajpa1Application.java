package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.entity.student;
import in.sp.main.service.*;

@SpringBootApplication
public class SpringbootDatajpa1Application 
{
	public static void main(String[] args)
	{
	ApplicationContext context=	SpringApplication.run(SpringbootDatajpa1Application.class, args);
		 StudentService stdr= context.getBean(StudentServiceimpl.class);
		    
		      student std=new student();
		         std.setId(101);
		         std.setName("pratap-singh");
		         std.setRollno(023);
		         std.setMarks(55.6f);
		           boolean status= stdr.addstudent(std);
		             if(status) {
		            	 System.out.println("success");
		             }
		             else {
		            	 System.out.println("failed");
		             }
	}
}
