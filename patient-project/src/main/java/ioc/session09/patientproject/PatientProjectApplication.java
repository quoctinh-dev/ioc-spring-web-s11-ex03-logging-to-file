package ioc.session09.patientproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class PatientProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientProjectApplication.class, args);
    }

}
