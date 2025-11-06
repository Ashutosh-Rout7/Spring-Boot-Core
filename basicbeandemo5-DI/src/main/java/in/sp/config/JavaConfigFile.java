 package in.sp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.beans.Address;
import in.sp.beans.Student;

@Configuration
public class JavaConfigFile 
{
	@Bean("stdobj1")
	public Student getstd1()
	{
		Student std1=new Student();
		 std1.setName("amit");
		 std1.setRollno(102);
		// std1.setAddr(getaddr());
		return std1;
	}
	@Bean
	public Address getaddr()
	{
		Address addr=new Address();
		  addr.setHouseno(111);
		  addr.setCity("odisha");
		  addr.setPincode(7542);
		  
		return addr;
	}

}
