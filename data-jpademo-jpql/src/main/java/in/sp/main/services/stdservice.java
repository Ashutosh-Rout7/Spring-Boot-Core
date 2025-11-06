package in.sp.main.services;

import java.util.List;

import in.sp.main.entity.student;
public interface stdservice 
{
	 boolean addstd(student std);
	    student getstd(int id);
	    student getstdByName(String name);
	    student getstdByNameAndCourse(String name, String course);
	    boolean checkstdByEmail(String email);
	    boolean deletestdByEmail(String email);
	    List<student> getAllstd();

}
