
package in.sp.main.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import in.sp.main.entity.student;

@Repository
public interface StdRepository extends JpaRepository<student, Integer>
{
	public student findById(int id);

	   // student findByName(String name);

	   // student findByNameAndCourse(String name, String course);

	   // boolean existsByEmail(String email);

	    //void deleteByEmail(String email);
}
