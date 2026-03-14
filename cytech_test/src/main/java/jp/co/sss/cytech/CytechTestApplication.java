package jp.co.sss.cytech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("jp.co.sss.cytech") 
public class CytechTestApplication {

    public static void main(String[] args) {
        SpringApplication.run(CytechTestApplication.class, args);
    }

}