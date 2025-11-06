package in.sp.main.aop;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class aopimplement 
{
	@Before("execution(* in.sp.main.services.TransactionServices.*(..))")
	public void logbefore()
	{
		System.out.println("logging before code....!!!");
	}
	@After("execution(* in.sp.main.services.TransactionServices.*(..))")
	public void logafter()
	{
		System.out.println("logging after code....!!!");
	}
	
}
