package com.upender;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Alien alien = new Alien();
//        alien.setAid(2);
//        alien.setName("umesh");
//        alien.setTech("Spring");
        Configuration config = new Configuration();
        config.addAnnotatedClass(com.upender.Alien.class);
        config.configure();

        SessionFactory factory = config.buildSessionFactory();

        Session session = factory.openSession();
        //create or add the data
//        Transaction transaction = session.beginTransaction();
//        session.persist(alien);
//        transaction.commit();
        // fetching the data
//        Alien a1 = session.find(Alien.class,1);
//        System.out.println(a1);
//        List<Alien> list = session.createQuery("from Alien", Alien.class).list();
//        for(Alien l : list){
//            System.out.println(l);
//        }
        //update
       Transaction transaction = session.beginTransaction();
//        session.merge(alien);
//        transaction.commit();
//
        Alien a1 = session.find(Alien.class,2);
        session.remove(a1);
        transaction.commit();
        session.close();
        factory.close();

    }
}
