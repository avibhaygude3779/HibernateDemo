package com.example2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Project started..");
        Configuration cfg = new Configuration();
       // cfg.addAnnotatedClass(com.example.Students.class);//Explicitly tell Hibernate about an annotated entity class
        cfg.addAnnotatedClass(Address.class);
        cfg.configure();
        SessionFactory factory = cfg.buildSessionFactory();


        Address ad = new Address();
        ad.setCity("pune");
        ad.setStreet("ABC chauk");
        ad.setAddedDate(LocalDate.now());
        ad.setX(454.4);
        ad.setOpen(true);
//        byte[] img = Files.readAllBytes(Path.of("src/main/java/com/example2/passport size photo.jpg"));
//        ad.setImage(img);

        Address ad2 = new Address();
        ad2.setCity("solapur");
        ad2.setStreet("Ambedkar chauk");
        ad2.setAddedDate(LocalDate.now());
        ad2.setX(454.4);
        ad2.setOpen(false);


//        // Read image safely
//        byte[] img2 = Files.readAllBytes(Path.of("src/main/java/com/example2/passport size photo.jpg"));
//        ad2.setImage(img2);

        Address ad3 = new Address();
        ad3.setCity("nashik");
        ad3.setStreet("Fashion street");
        ad3.setOpen(true);
        ad3.setAddedDate(LocalDate.now());
        ad3.setX(12.2);



        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();

        session.persist(ad);
        session.persist(ad2);
        session.persist(ad3);
        transaction.commit();


        session.close();
        factory.close();
        System.out.println("Done...");

    }
}