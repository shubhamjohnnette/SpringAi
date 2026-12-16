package com.resuming;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class CurdOperations implements Crud{
    SessionFactory sf = new Configuration().addAnnotatedClass(com.resuming.Student.class).configure().buildSessionFactory();
    Session session = sf.openSession();
    @Override
    public void create(Object object) {
       session.persist((Student) object );
    }

    @Override
    public void update(Object object) {

    }

    @Override
    public void read(Object id) {

    }

    @Override
    public void delete(Object object) {

    }
}
