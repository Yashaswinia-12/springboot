package org.example.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbootApplication {

    public static void main(String[] args) {
        ApplicationContext context=SpringApplication.run(SpringbootApplication.class, args);

        Employee emp=context.getBean(Employee.class);
        emp.code();
        Employee emp2=context.getBean(Employee.class);
        emp2.code();
        System.out.println("hello world");
      //  System.out.println(emp.getAge());
    }

}
