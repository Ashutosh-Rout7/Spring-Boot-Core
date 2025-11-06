package in.sp.main.beans;
import org.springframework.stereotype.Component;

@Component
public class student 
{
  private String name;
  private int rollno;
  private String email;
  private String password;
  private String phno;
  private String city;
  public String getPassword() {
	return password;
}
  public void setPassword(String password) {
	this.password = password;
  }

  public String getCity() {
	return city;
}
  public void setCity(String city) {
	this.city = city;
  }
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
  public String getPhno() {
	return phno;
  }
  public void setPhno(String phno) {
	this.phno = phno;
  }
}
