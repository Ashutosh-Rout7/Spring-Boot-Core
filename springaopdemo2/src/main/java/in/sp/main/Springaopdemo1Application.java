package in.sp.main;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.sp.main.services.TransactionService;

@SpringBootApplication
public class Springaopdemo1Application
{
	public static void main(String[] args)
	{
	ApplicationContext context=	SpringApplication.run(Springaopdemo1Application.class, args);
	 TransactionService ts=  context.getBean( TransactionService.class);
      
     ts.upiTransaction();
     ts.internetBankingTransaction(10000);
     ts.mobileBankingTransaction();
  }
}
