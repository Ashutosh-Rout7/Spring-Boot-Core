package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.student;

@Repository
public interface StrudentRepository extends JpaRepository<student, Integer>
{
  //provide a query method
	public student findByRollno(int rollno);
	
}
