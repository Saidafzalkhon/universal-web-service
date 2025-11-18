package uz.java.dev.universalwebservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class UniversalWebServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(UniversalWebServiceApplication.class, args);
    }

}
