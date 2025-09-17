package poly.edu.ssp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"poly.edu"})
public class SpringStarterProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringStarterProjectApplication.class, args);
    }

}
