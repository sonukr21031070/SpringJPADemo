package com.example.SpringJPADemo;

import com.example.SpringJPADemo.controller.StudentController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringJPADemoApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(com.example.SpringJPADemo.SpringJPADemoApplication.class, args);
        StudentController controller = context.getBean(StudentController.class);
    }
}