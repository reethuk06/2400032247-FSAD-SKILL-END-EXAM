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
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // 🔹 INSERT Operation
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Dell i5", new Date(), "Available");
        session.save(p1);

        tx.commit();
        System.out.println("Record Inserted with ID: " + p1.getId());

        // 🔹 UPDATE Operation using HQL
        session.beginTransaction();

        int updateId = p1.getId(); // use inserted ID

        String hql = "UPDATE Product SET name = :n, status = :s WHERE id = :id";
        Query query = session.createQuery(hql);
        query.setParameter("n", "Gaming Laptop");
        query.setParameter("s", "Out of Stock");
        query.setParameter("id", updateId);

        int result = query.executeUpdate();

        session.getTransaction().commit();

        System.out.println(result + " Record Updated");

        session.close();
        factory.close();
    }
}