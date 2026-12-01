package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaptopMain {
    public static void main(String[] args){
        Laptops laptops=new Laptops();
        laptops.setId(1);
        laptops.setPrice(50000);
        laptops.setRam(8);
//        Laptops laptops1=new Laptops();
//        laptops1.setId(2);
//        laptops1.setPrice(70000);
//        laptops1.setRam(12);

        SessionFactory sf=new Configuration().addAnnotatedClass(Laptops.class).configure().buildSessionFactory();

        Session session=sf.openSession();
//        session.persist(laptops);
//        session.persist(laptops1);

        Transaction transaction=session.beginTransaction();
        //session.close();
        //sf.close();

        Laptops laptops1=new Laptops();
        laptops1.setId(2);
        laptops1.setPrice(80000);
        laptops1.setRam(12);
        session.merge(laptops1);
        transaction.commit();

        Laptops laptops3=session.get(Laptops.class,2);
        System.out.println(laptops3);



    }
}
