package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert record using persistent object
        Delivery d = new Delivery(1,"Gayatri","2026-03-11","Delivered");
        session.save(d);

        tx.commit();
        System.out.println("Record Inserted");

        session.beginTransaction();

        // Delete using HQL positional parameter
        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1,1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println("Deleted Records: "+result);

        session.close();
    }
}