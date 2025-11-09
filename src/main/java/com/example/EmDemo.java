package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmDemo {
    public static void main(String[] args)
    {
        System.out.println("project started...");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        // Student 1
        Student student1 = new Student();
        student1.setId(20);
        student1.setName("Akash");
        student1.setCity("mithi");

        Certificate certificate = new Certificate();
        certificate.setCourse("java");
        certificate.setDuration("2 month");
        student1.setCerti(certificate);

        // Student 2
        Student student2 = new Student();
        student2.setId(15); // unique ID
        student2.setName("Ali");
        student2.setCity("hyderabad");

        Certificate certificate1 = new Certificate();
        certificate1.setCourse("python");
        certificate1.setDuration("3 month");
        student2.setCerti(certificate1); //  correct assignment

        Session s= factory.openSession();
        Transaction tx= s.beginTransaction();

        s.save(student1);
        s.save(student2);

        tx.commit();
        s.close();
        factory.close();


    }
}
