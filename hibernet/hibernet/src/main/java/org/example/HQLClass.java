package org.example;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class HQLClass {
    public static void main(String[] args){
        SessionFactory sf=new Configuration().addAnnotatedClass(Laptops.class).configure().buildSessionFactory();

        Session session=sf.openSession();
        Query query=session.createQuery("from Laptops",Laptops.class);
        System.out.println(query);

        List<Laptops> list=query.getResultList();
        for(Laptops lap:list){
            System.out.println(lap);
        }

        Query query2=session.createQuery("from Laptops where price>50000",Laptops.class);


        List<Laptops> list2=query2.getResultList();
        System.out.println("Laptops details above 50k");
        for(Laptops lap:list2){
            System.out.println(lap);
        }

        Query query3=session.createQuery("select price from Laptops");


        List<Integer> list3=query3.getResultList();
        System.out.println("Laptops price");
        for(Integer lap:list3){
            System.out.println(lap);
        }



    }
}
