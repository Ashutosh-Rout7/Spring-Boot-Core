package in.sp.main.services;

import in.sp.main.entity.student;

public interface stdservice 
{
	public boolean addstd(student std);   //we can also return void 
	
	public student getstd(int id);

	
	
	
	/*
	  📌 Explanation of Return Types:-

     1)addStd(Student std) → boolean → true if saved.

     2)getStd(int id) → Student → returns object or null.

     3)getAllStd() → List<Student> → returns list of all students.

     4)updateStd(Student std) → boolean → true if updated, false if not found.

     5)deleteStd(int id) → boolean → true if deleted, false if not found.

        6)deleteAllStd() → boolean → true if all deleted successfully.
	 */
}
