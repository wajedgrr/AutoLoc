package tn.esprit.wajedguermessi4emiot3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAspectJAutoProxy
public class Wajedguermessi4emiot3Application {

    public static void main(String[] args) {
        SpringApplication.run(Wajedguermessi4emiot3Application.class, args);
    }

}
