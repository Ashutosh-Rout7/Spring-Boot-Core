package in.sp.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entity.student;
import in.sp.main.repository.StudentRepository;

@Service
public class StudentServiceimpl implements StudentService
{
	//get StudentRepository reference:
	@Autowired
	private StudentRepository stdr;
	//============================insertion=========================
	@Override
	public boolean addstudent(student std) 
	{
		try 
		{
			stdr.save(std);
			return true;
		}
		catch (Exception e) {
			e.printStackTrace();
			return false;
		}		
	}
	//==================updation=====================================
	@Override
	public boolean updatestddetails(int id, float marks) 
	{
		try 
		{
			Optional<student> op= stdr.findById(id);
			  student std= op.get();
			  
			    std.setMarks(marks);
			  stdr.save(std);
			return true;
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
	}
	//====================deletion============================
	@Override
	public boolean deletestddetailsbyid(int id) 
	{
		try 
		{
			stdr.deleteById(id);
			return true;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return false;
		}
	   
		
	}
	//==================deletion all===================================================
	@Override
	public boolean deleteallstddetails() 
	{
		try
		{
			stdr.deleteAll();
			return true;
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
			return false;
		}
	}
	//======================select====================================================
	@Override
	public student getstddetailsbyid(int id) 
	{
		Optional<student> op=stdr.findById(id);
		   if(op.isPresent())
		   {
			   return op.get();
		   }
		   else {
			   return null;
		   }
	}
	//======================select all====================================================
	@Override
	public List<student> getallstddetails() 
	{  
		return stdr.findAll();	
	}

}
