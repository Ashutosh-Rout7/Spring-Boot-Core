package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.student;

@Repository
public interface StrudentRepository extends JpaRepository<student, Integer>
{
	  // 2. Using @Query (JPQL / HQL)
    @Query("SELECT s FROM student s WHERE s.rollno = :rollno")
    student getStudentByRollno(@Param("rollno") int rollno);
}
