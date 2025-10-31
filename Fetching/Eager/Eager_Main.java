package com.Fetching.Eager;

import com.Fetching.Lazy.fe_answer;
import com.Fetching.Lazy.fe_question;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class Eager_Main {
    public static void main(String[] args) {
        Session session = new Configuration()
                .configure()
                .addAnnotatedClass(Eager_Question.class)
                .addAnnotatedClass(Eager_Answers.class)
                .buildSessionFactory()
                .openSession();

        Eager_Question q1 = new Eager_Question();
        q1.setQuestionId(1);
        q1.setQuestion("what is java?");

        Eager_Answers ans = new Eager_Answers();
        ans.setAnsId(101);
        ans.setAnswer("Java is a programing language");

       Eager_Answers ans2 = new Eager_Answers();
        ans2.setAnsId(102);
        ans2.setAnswer("java is a oop ");

        List<Eager_Answers> list = new ArrayList<>();
        list.add(ans);
        list.add(ans2);

        q1.setAns(list);


        session.persist(q1);
        session.persist(ans);
        session.persist(ans2);

        Eager_Question que = session.find(Eager_Question.class,1);
        System.out.println(que.getQuestionId());
        System.out.println(que.getQuestion());

        //Eager Fetching
        System.out.println(que.getAns().size()); // all answer are loaded when we explicitly called getter or size

        //Transaction tx = session.beginTransaction();
        //tx.commit();

        System.out.println("Done...");
    }
}
