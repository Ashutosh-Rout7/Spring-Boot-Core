package in.sp.main.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import in.sp.main.entity.student;
import in.sp.main.repository.StdRepository;

@Service
public class stdserviceimpl implements stdservice
{
    @Autowired
    private StdRepository repo;

    @Override
    public boolean addstd(student std) 
    {
        try {
            repo.save(std);   // insert or update
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public student getstd(int id)
    {
        // Using JPQL query method from repository
        return repo.getStudentById(id);
    }

    @Override
    public student getstdByName(String name) 
    {
        return repo.getStudentByName(name);
    }

    @Override
    public student getstdByNameAndCourse(String name, String course) 
    {
        return repo.getStudentByNameAndCourse(name, course);
    }

    @Override
    public boolean checkstdByEmail(String email) 
    {
        return repo.checkIfExistsByEmail(email);
    }

    @Override
    public boolean deletestdByEmail(String email) 
    {
        try {
            repo.deleteStudentByEmail(email);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public List<student> getAllstd() 
    {
        return repo.findAll();   // inherited from JpaRepository
    }
}
