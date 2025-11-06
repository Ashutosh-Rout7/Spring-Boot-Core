package in.sp.main.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import in.sp.main.entity.student;

@Repository
public class DbOperation 
{
    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void addstudent(student std) 
    {
        try
        {
            em.persist(std);
            System.out.println("success");
        } 
        catch (Exception e)
        {
            System.out.println("failed");
            e.printStackTrace();
            throw e; // let Spring handle rollback
        }
    }
}
