package com.example.map.Answer;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mapDemo {
    public static void main(String[] args) {
        org.hibernate.cfg.Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();

        // create questions
        Question q1 = new Question();
        q1.setQuestionId(1212);
        q1.setQuestion("What is Java?");

        Question q2 = new Question();
        q2.setQuestionId(242);
        q2.setQuestion("What is Collection?");

        // create answers
        Answer answer1 = new Answer();
        answer1.setAnswerId(344);
        answer1.setAnswer("Java is an object-oriented programming language.");
        q1.setAnswer(answer1);   // link q1 → answer1

        Answer answer2 = new Answer();
        answer2.setAnswerId(345);
        answer2.setAnswer("Collection is an API to work with objects in Java.");
        q2.setAnswer(answer2);   // link q2 → answer2

        // session
        Session s = factory.openSession();
        Transaction tx = s.beginTransaction();

        s.save(answer1);
        s.save(answer2);
        s.save(q1);
        s.save(q2);


        tx.commit();
        s.close();
        factory.close();

    }
}
