package in.sp.main.aspects;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//we provide all aspects class inside this packages...
@Aspect
@Component
public class LoggingAspect 
{
	//@Before("execution(* in.sp.main.services.TransactionService.upiTransaction() )") //specify
		@Before("execution(* in.sp.main.services.TransactionService.*() )")
	public void logging()
	{
		System.out.println("-----logging code---");
	}

}
