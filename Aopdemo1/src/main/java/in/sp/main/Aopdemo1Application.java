package in.sp.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.services.TransactionServices;

@SpringBootApplication
public class Aopdemo1Application {
	public static void main(String[] args)
	{
	      ApplicationContext context=SpringApplication.run(Aopdemo1Application.class, args);
	      TransactionServices tcs=  context.getBean(TransactionServices.class);
	          tcs.paybyupi();
	          tcs.paybymobile();
	          tcs.paybybank();
	}

}
