package com.map.ManyToOne;

import com.map.OneToOne.Answer;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class MTO_Main {
    public static void main(String[] args) {
        System.out.println("Project started...");
        Session session = new Configuration()
                .configure()
                .addAnnotatedClass(MTO_Answer.class)
                .addAnnotatedClass(MTO_Question.class)
                .buildSessionFactory()
                .openSession();

        MTO_Question q1 = new MTO_Question();
        q1.setQuestion_id(1);
        q1.setQuestion("what is java?");

        MTO_Answer ans = new MTO_Answer();
        ans.setAns_id(101);
        ans.setAnswer("Java is a programing language");
        ans.setQuestion(q1);

        MTO_Answer ans2 = new MTO_Answer();
        ans2.setAns_id(102);
        ans2.setAnswer("java is a oop ");
        ans2.setQuestion(q1);

        List<MTO_Answer> list = new ArrayList<>();
        list.add(ans);
        list.add(ans2);

        q1.setAns(list);

        session.persist(ans);
        session.persist(ans2);
        session.persist(q1);

        Transaction tx = session.beginTransaction();
        tx.commit();

        System.out.println("Done...");
    }
}
