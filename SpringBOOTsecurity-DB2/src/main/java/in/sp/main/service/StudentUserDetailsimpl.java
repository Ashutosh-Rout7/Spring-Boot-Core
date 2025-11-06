package in.sp.main.service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import in.sp.main.entity.Student;
import in.sp.main.repository.StudentRepository;


@Service
public class StudentUserDetailsimpl implements UserDetailsService
{
	//this interface used to get the userdetails:
	   
	@Autowired
	   private StudentRepository stdrepo;
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException 
	{
	   Optional<Student> op_std=	stdrepo.findByEmail(email);
		
	   if(op_std.isPresent())
	   {
		  Student std=op_std.get();
		    User user=new User(std.getEmail(), std.getPassword(), Collections.emptyList());
		   
		   return user;
	   }
	   else {
		   throw new UsernameNotFoundException("student not found");
	   }
		
	}
	
	

}
