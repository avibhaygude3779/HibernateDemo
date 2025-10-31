package com.Fetching.Lazy;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class fe_main {
    public static void main(String[] args) {
        Session session = new Configuration()
                .configure()
                .addAnnotatedClass(fe_question.class)
                .addAnnotatedClass(fe_answer.class)
                .buildSessionFactory()
                .openSession();

        fe_question q1 = new fe_question();
        q1.setQuestionId(1);
        q1.setQuestion("what is java?");

        fe_answer ans = new fe_answer();
        ans.setAnsId(101);
        ans.setAnswer("Java is a programing language");

        fe_answer ans2 = new fe_answer();
        ans2.setAnsId(102);
        ans2.setAnswer("java is a oop ");

        List<fe_answer> list = new ArrayList<>();
        list.add(ans);
        list.add(ans2);

        q1.setAns(list);

        session.persist(q1);
        session.persist(ans);
        session.persist(ans2);

        fe_question que = session.find(fe_question.class,1);
        System.out.println(que.getQuestionId());
        System.out.println(que.getQuestion());

        //lazy fetching
        System.out.println(que.getAns().size()); // all answer are loaded when we explicitly called

//        Transaction tx = session.beginTransaction();
//        tx.commit();

        System.out.println("Done...");
    }
}
