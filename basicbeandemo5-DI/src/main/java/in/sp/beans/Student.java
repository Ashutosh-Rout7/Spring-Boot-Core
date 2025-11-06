package in.sp.beans;

import org.springframework.beans.factory.annotation.Autowired;

//here no need to create @component annotation bcz we use javaconfigfile

//in case of one object creation we use this annotation,here we also use on both bean class.
public class Student
{
	@Autowired
	private Address addr;
	
	public Address getAddr() {
		return addr;
	}

	public void setAddr(Address addr) {
		this.addr = addr;
	}

	private String name;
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
		 System.out.println(addr);
	}
}
