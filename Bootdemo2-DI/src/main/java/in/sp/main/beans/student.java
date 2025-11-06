package in.sp.main.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class student
{
	@Autowired
	private employee emp;
	
	
	@Value("Ayush jena")
	private String name;
	
	@Value("028")
	private int rollno;
	
	@Value("ABIT")
	private String college;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public void displayall()
	{
		System.out.println("Name: "+name);
		System.out.println("Roll no: "+rollno);
		System.out.println("College: "+college);
		System.out.println(emp.getEmpname());
		System.out.println(emp.getWork());
		System.out.println(emp.getCompany());
		
	}
}
