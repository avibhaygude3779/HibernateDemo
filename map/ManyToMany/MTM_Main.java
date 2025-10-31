package com.map.ManyToMany;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class MTM_Main {
    public static void main(String[] args) {
        Session session = new Configuration()
                .configure()
                .addAnnotatedClass(MTM_Employee.class)
                .addAnnotatedClass(MTM_Projects.class)
                .buildSessionFactory()
                .openSession();

        MTM_Employee emp1 = new MTM_Employee();
        emp1.setEmpId(1);
        emp1.setEmpName("mahesh");

        MTM_Employee emp2 = new MTM_Employee();
        emp2.setEmpId(2);
        emp2.setEmpName("avinash");

//        MTM_Employee emp3 = new MTM_Employee();
//        emp3.setEmpId(3);
//        emp3.setEmpName("soma");

        MTM_Projects p1 = new MTM_Projects();
        p1.setProjectId(101);
        p1.setProjectName("ChatBot");

        MTM_Projects p2 = new MTM_Projects();
        p2.setProjectId(102);
        p2.setProjectName("train ticket reservation system");

//        MTM_Projects p3 = new MTM_Projects();
//        p3.setProjectId(103);
//        p3.setProjectName("Atm Machine ");

        List<MTM_Projects> Pro_list = new ArrayList<>();
        Pro_list.add(p1);
        Pro_list.add(p2);

//        List<MTM_Projects> Pro_list2 = new ArrayList<>();
//        Pro_list2.add(p1);
//        Pro_list2.add(p3);

        emp1.setProjects(Pro_list);
       // emp2.setProjects(Pro_list2);

        List<MTM_Employee> emp_list = new ArrayList<>();
        emp_list.add(emp1);
        emp_list.add(emp2);

//        List<MTM_Employee> emp_list2 = new ArrayList<>();
//        emp_list2.add(emp3);

        p1.setEmps(emp_list);
       // p2.setEmps(emp_list2);

        session.persist(p1);
        session.persist(p2);
       // session.persist(p3);
        session.persist(emp1);
        session.persist(emp2);
       // session.persist(emp3);

        Transaction tx = session.beginTransaction();
        tx.commit();
        session.close();
        System.out.println("Done...");



    }
}
