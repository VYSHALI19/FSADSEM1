package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {

        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Service s = new Service();
        s.setId(1);
        s.setName("Cloud Service");
        s.setDate(new Date());
        s.setStatus("Active");

        session.save(s);

        tx.commit();

        // UPDATE USING HQL
        session.beginTransaction();

        Query q = session.createQuery(
        "update Service set name=:n, status=:s where id=:i");

        q.setParameter("n","Database Service");
        q.setParameter("s","Updated");
        q.setParameter("i",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Records Updated = " + result);

        session.close();
        sf.close();
    }
}