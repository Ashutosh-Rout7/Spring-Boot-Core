package in.sp.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("stdobj")         //automatically object created
public class Student
{
	@Value("ayush")
	private String name;
	
	@Value("101")
	private int rollno;
	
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

	public void display()
	{
		System.out.println("hello ashutosh..........!!");
		 System.out.println(name);
		 System.out.println(rollno);
	}
}
