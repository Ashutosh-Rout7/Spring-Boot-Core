package in.sp.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>
{
	   // Derived query method
   public Optional<Student> findByRollno(int rollno);
}
