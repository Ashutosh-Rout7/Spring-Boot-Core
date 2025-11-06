package in.sp.main;
import in.sp.main.service.DbServiceImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import in.sp.main.service.*;
//import in.sp.main.dao.*;

@SpringBootApplication
public class DaoDesignpattern1Application
{

   

	public static void main(String[] args) 
	{
		ApplicationContext context=SpringApplication.run(DaoDesignpattern1Application.class, args);
		//CrudOperations ci=context.getBean(CrudOperationsImpl.class);
		   DbService dbs= context.getBean(DbServiceImpl.class);
		// boolean value=ci.insertvalues("201", "vivo-book", "60k");
		   boolean value=dbs.insertservice("401", "hp-victus", "55k");  //call service method
		   if(value) 
		   {
			   System.out.println("insertion success");
		   }
		   else {
			   System.out.println("faioled");
		   }
	}

}
