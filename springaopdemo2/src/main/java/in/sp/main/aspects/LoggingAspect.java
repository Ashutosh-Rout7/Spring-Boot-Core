package in.sp.main.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

//we provide all aspects class inside this packages...
@Aspect
@Component
public class LoggingAspect 
{
	
	@Before("execution(* in.sp.main.services.TransactionService.*(..) )")  //for parameters
	public void loggingbefore()
	{
		System.out.println("-----logging code---");
	}

	@After("execution(* in.sp.main.services.TransactionService.*(..) )")  //for parameters
	public void loggingafter()
	{
		System.out.println("-----logging code---");
	}
 //we can use @around 
/*	@Around("execution(* in.sp.main.services.TransactionService.*(..) )")
	public void loggingaround(ProceedingJoinPoint joinPoint) throws Throwable
	{
		System.out.println("=======logging code(before)========");
		   joinPoint.proceed();
		   
		   System.out.println("=======logging code(after)========");
	}
 */
}
