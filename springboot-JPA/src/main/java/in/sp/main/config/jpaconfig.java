package in.sp.main.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class jpaconfig
{
    @Autowired
    private EntityManagerFactory emf;    //automatic set

    @Bean
    public EntityManager getEntityManager() 
    {
        return emf.createEntityManager();
    }
}
