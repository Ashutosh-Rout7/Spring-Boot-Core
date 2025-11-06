
package in.sp.main.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import in.sp.main.entity.student;
import jakarta.transaction.Transactional;

@Repository
public interface StdRepository extends JpaRepository<student, Integer>
{
	  @Query("SELECT s FROM student s WHERE s.id = :id")
	    student getStudentById(@Param("id") int id);

	    @Query("SELECT s FROM student s WHERE s.name = :name")
	    student getStudentByName(@Param("name") String name);

	    @Query("SELECT s FROM student s WHERE s.name = :name AND s.course = :course")
	    student getStudentByNameAndCourse(@Param("name") String name, @Param("course") String course);

	    @Query("SELECT CASE WHEN COUNT(s) > 0 THEN TRUE ELSE FALSE END FROM student s WHERE s.email = :email")
	    boolean checkIfExistsByEmail(@Param("email") String email);

	    @Modifying
	    @Transactional
	    @Query("DELETE FROM student s WHERE s.email = :email")
	    void deleteStudentByEmail(@Param("email") String email);
	
}
