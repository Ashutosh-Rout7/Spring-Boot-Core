package in.sp.main.service;

import java.util.List;

import in.sp.main.entity.student;

public interface StudentService 
{
	//basic crud operation methods:-
	public boolean addstudent(student std);
	public boolean updatestddetails(int id,float marks);
	public boolean deletestddetailsbyid(int id);
	public boolean deleteallstddetails();
	public student getstddetailsbyid(int id);
	public List<student> getallstddetails();

}
