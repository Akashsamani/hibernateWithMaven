package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class App {
    public static void main(String[] args)
    {
        System.out.println("project started...");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        // create student
        Student st= new Student();
        st.setId(103);
        st.setName("kumar");
        st.setCity("Karachi");
        System.out.println(st);


        // create address
        Address ad= new Address();
        ad.setStreet("street1");
        ad.setCity("HYD");
        ad.setOpen(true);
        ad.setAddedDate(new Date());
        ad.setX(123.32);

        Session session= factory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(st);
        session.save(ad);
        tx.commit();
        session.close();
        System.out.println("Done..");
    }
}
