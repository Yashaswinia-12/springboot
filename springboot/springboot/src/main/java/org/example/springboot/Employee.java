package org.example.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")// singleton is used by default

public class Employee {

    Employee(){
        System.out.println("employee const");
    }
    @Autowired// address will be passed
    @Qualifier("laptop") // specific
    private Computer com;

//    @Value("10");
//   private int age;

//    public int getAge() {
//        return age;
//    }
//    @Value("23");
//
//    public void setAge(int age) {
//        this.age = age;
//    }

    //    @Autowired
//    Employee (Laptop lap){
//
//    }
 //   private Laptop lap=new Laptop();
//    public void setLap(Laptop lap) {
//        this.lap = lap;
//    }

    void code(){
       // lap.compile();
        com.compile();
        System.out.println("Coding");
    }




}
