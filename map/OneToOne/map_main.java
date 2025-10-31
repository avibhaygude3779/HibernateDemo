package com.map.OneToOne;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class map_main {
    public static void main(String[] args) {
        System.out.println("Project started..");
        Session session = new Configuration()
                .configure()
                .addAnnotatedClass(Answer.class)
                .addAnnotatedClass(Questions.class)
                .buildSessionFactory()
                .openSession();

        Questions q1 = new Questions();
        q1.setQuestion_id(1);
        q1.setQuestion("what is java?");

        Questions q2 = new Questions();
        q2.setQuestion_id(2);
        q2.setQuestion("what is collection?");

        Answer ans = new Answer();
        ans.setAns_id(101);
        ans.setAns("Java is a programing language");

        Answer ans2 = new Answer();
        ans2.setAns_id(102);
        ans2.setAns("collection is container which is used to store a group of object as single entity");
        session.persist(ans);
        session.persist(ans2);
        q1.setAns(ans);
        q2.setAns(ans2);
        Transaction tx = session.beginTransaction();
        session.persist(q1);
        session.persist(q2);
        tx.commit();
        session.close();
        System.out.println("Done...");


    }
}
