package in.sp.main;
import in.sp.beans.Student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication(scanBasePackages = "in.sp")
public class Basicbeandemo1Application 
{

    public static void main(String[] args) 
    {	
        ApplicationContext context=SpringApplication.run(Basicbeandemo1Application.class, args);
        //Student std= context.getBean(Student.class);  
        Student std= (Student)context.getBean("stdobj");
             std.display();
    }
    
}
