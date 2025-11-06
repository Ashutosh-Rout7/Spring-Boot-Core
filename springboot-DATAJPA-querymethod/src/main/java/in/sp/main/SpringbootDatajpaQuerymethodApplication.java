package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.entity.student;
import in.sp.main.service.*;

@SpringBootApplication
public class SpringbootDatajpaQuerymethodApplication 
{

	public static void main(String[] args) 
	{
	   ApplicationContext context=SpringApplication.run(SpringbootDatajpaQuerymethodApplication.class, args);
	   StudentService stdr= context.getBean(StudentServiceimpl.class);
	     student std= stdr.getstddetailsbyrollno(102);
	       if(std !=null)
	       {
	    	   System.out.println("success");
	    	     System.out.println(std.getId());
	    	     System.out.println(std.getName());
	    	     System.out.println(std.getRollno());
	    	     System.out.println(std.getMarks());
	       }
	       else {
	    	   System.out.println("failed");
	       }
	}

}
