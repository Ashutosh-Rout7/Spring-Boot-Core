package in.sp.main;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import in.sp.main.entity.student;
import in.sp.main.services.stdserviceimpl;

@SpringBootApplication
public class DataJpademoApplication
{
	public static void main(String[] args) 
	{
	  ApplicationContext context=SpringApplication.run(DataJpademoApplication.class, args);
	  stdserviceimpl dao= context.getBean(stdserviceimpl.class);
	  /*student std=new student();
	        std.setId(101);
	        std.setName("Ashutosh Rout");
	        std.setRollno(023);
	        std.setEmail("ashutosh@gmail.com");
	        std.setCity("bhubaneswar");
	        
	      boolean status= dao.addstd(std);
	      if(status)
	      {
	    	 System.out.println("inserted successfully");
	      }
	      else
	      {
	    	  System.out.println("failed");
	      }
	     */
	        
	       student std= dao.getstd(101);
	         if(std !=null)
	         {
	        	 System.out.println("success");
	        	 System.out.println(std.getId());
	        	 System.out.println(std.getName());
	        	 System.out.println(std.getRollno());
	        	 System.out.println(std.getEmail());
	        	 System.out.println(std.getCity());
	         }
	         else {
	        	 System.out.println("failed");
	         }
	}

}
