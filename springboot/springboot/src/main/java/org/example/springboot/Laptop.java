package org.example.springboot;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer{
    public void compile(){
        System.out.println("compile the code using laptop");
    }
}
