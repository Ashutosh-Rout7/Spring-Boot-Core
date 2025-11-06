package in.sp.main;
import in.sp.beans.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import jakarta.annotation.PostConstruct;

@SpringBootApplication(scanBasePackages = "in.sp")
public class Basicbeandemo1Application 
{
	@Autowired   //inject object value
	private Student std;
	  
    public static void main(String[] args) 
    {	
      SpringApplication.run(Basicbeandemo1Application.class, args);
             
    }
    
    //way-2)
    @PostConstruct     //automatically bean initilized
     public void m1()
     {
    	 std.display();
     }
}
