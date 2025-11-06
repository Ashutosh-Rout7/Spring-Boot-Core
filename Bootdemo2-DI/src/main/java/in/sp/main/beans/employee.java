package in.sp.main.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class employee 
{
	@Value("Ashutosh Rout")
	private String empname;
	
	@Value("java devloper")
	private String work;
	
	@Value("facebook")
	private String company;

	public String getEmpname() {
		return empname;
	}

	public void setEmpname(String empname) {
		this.empname = empname;
	}

	public String getWork() {
		return work;
	}

	public void setWork(String work) {
		this.work = work;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	@Override
	public String toString() 
	{
		return "employee [empname=" + empname + ", work=" + work + ", company=" + company + "]";
	}
	
	

}
