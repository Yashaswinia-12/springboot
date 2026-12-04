package org.example.springboot;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary// used for priority
public class Desktop implements Computer{
    public void compile(){
        System.out.println("compile the code suing Desktop");
    }
}
