package in.sp.main;

import java.util.List;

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
		    
		    /* student std=new student();
		         std.setId(104);
		         std.setName("amit nayak");
		         std.setRollno(026);
		         std.setMarks(85.6f);
		           boolean status= stdr.addstudent(std);
		             if(status) {
		            	 System.out.println("success");
		             }
		             else {
		            	 System.out.println("failed");
		             }
		           */
		/*student std= stdr.getstddetailsbyid(104);
		 if(std !=null)
		 {
			 System.out.println("success");
			 System.err.println(std.getId());
			 System.out.println(std.getName());
			 System.out.println(std.getRollno());
			 System.out.println(std.getMarks());
		 }
		 else
		 {
			 System.out.println("failed");
		 }
		*/
		/*List<student> std_list= stdr.getallstddetails();
		   for(student mylist:std_list)
		   {
			   System.err.println(mylist.getId());
				 System.out.println(mylist.getName());
				 System.out.println(mylist.getRollno());
				 System.out.println(mylist.getMarks());
		   }
		  */
		/*boolean status= stdr.updatestddetails(101, 90.5f);
		 if(status) {
        	 System.out.println("success");
         }
         else {
        	 System.out.println("failed");
         }
        */
		/* boolean status= stdr.deletestddetailsbyid(101);
		 if(status) {
        	 System.out.println("success");
         }
         else {
        	 System.out.println("failed");
         }
        */
		 boolean status= stdr.deleteallstddetails();
		 if(status) {
        	 System.out.println("success");
         }
         else {
        	 System.out.println("failed");
         }
	}
}
