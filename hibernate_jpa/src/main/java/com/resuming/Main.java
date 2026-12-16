package com.resuming;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {
    Student s = new Student(3,"shikha yadav","Dart");
        Configuration configuration = new Configuration();
        configuration.addAnnotatedClass(com.resuming.Student.class);
        configuration.configure();
        SessionFactory factory = configuration.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
//        session.persist(s);
        session.merge(s);
        session.remove(s);

        Student a = session.find(Student.class,1); // Eager fetching this behave anti of Lazy fetching
        Student a1 = session.get(Student.class,1);
        Student a2 = session.byId(Student.class).getReference(1);  //Lazy fetching when data is used after fetch will fire query  if isnt used wont fire query
        System.out.println(a1);
        assert a != null;
        System.out.println(a);
//        session
        transaction.commit();
    }
}