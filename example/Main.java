package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        System.out.println("project started ");
        Session session = new Configuration()
                            .configure()
                            .addAnnotatedClass(Students.class)
                            .addAnnotatedClass(Certificate.class)
                            .buildSessionFactory()
                            .openSession();
        Students s1 = new Students();
        s1.setName("mahesh");
        s1.setAge(21);

        Students s2 = new Students();
        s2.setName("avinash");
        s2.setAge(22);

        Certificate c1 = new Certificate();
        c1.setCourse("java full stack");
        c1.setDuration("8 Months");

        Certificate c2 = new Certificate();
        c2.setCourse("java backend");
        c2.setDuration("6 Months");

        s1.setCertificate(c1);
        s2.setCertificate(c2);

        session.persist(s1);
        session.persist(s2);

        Transaction tx = session.beginTransaction();
        tx.commit();
        session.close();
        System.out.println("Done...!!!");
    }
}
