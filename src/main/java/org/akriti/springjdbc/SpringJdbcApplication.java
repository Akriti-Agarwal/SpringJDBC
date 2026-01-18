package org.akriti.springjdbc;

import org.akriti.springjdbc.Model.Alien;
import org.akriti.springjdbc.repo.AlienRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJdbcApplication {

    public static void main(String[] args) {
        ApplicationContext cont= SpringApplication.run(SpringJdbcApplication.class, args);
        Alien a1=(Alien)cont.getBean(Alien.class);
        a1.setId(1);
        a1.setName("Avi");
        a1.setTech("JAVA");
        AlienRepo repo= cont.getBean(AlienRepo.class);
        repo.save(a1);
        System.out.println(repo.findAll());

    }

}
