package in.sp.main.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class student 
{
	@Value("sudarshan")
	private String name;
	
	@Value("142")
	private int rollno;
	
	@Value("sipu@gamil.com")
	private String email;
	
	@Value("paradeep")
	private String city;
	
	@Value("754141")
	private String pincode;
	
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPincode() {
		return pincode;
	}
	public void setPincode(String pincode) {
		this.pincode = pincode;
	}
	
	public void displaystd()
	{
		System.out.println("Name: "+name);
		System.out.println("Rollno: "+rollno);
		System.out.println("Email: "+email);
		System.out.println("City: "+city);
		System.out.println("Pin code: "+pincode);
	}
	
	

}
