package in.sp.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.student;

@Repository
public interface StudentRepository extends JpaRepository<student, Integer>
{
	//having crud operation metghods,flush methods:
	

}
