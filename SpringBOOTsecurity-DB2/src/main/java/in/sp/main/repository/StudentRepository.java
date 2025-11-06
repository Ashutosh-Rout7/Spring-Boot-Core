package in.sp.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>
{
	// Custom query method by field name
    public Optional<Student> findByEmail(String email);
    
    //get the email and stored inside User(predefined interface)
}
