package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();

        // INSERT
        Transaction tx1 = s.beginTransaction();
        Movie m = new Movie();
        m.setName("RRR");
        m.setReleaseDate(new Date());
        m.setStatus("Released");
        s.save(m);
        tx1.commit();

        // UPDATE using HQL
        Transaction tx2 = s.beginTransaction();
        Query q = s.createQuery("update Movie set name=?1, status=?2 where id=?3");
        q.setParameter(1, "RRR Updated");
        q.setParameter(2, "Blockbuster");
        q.setParameter(3, m.getId());
        q.executeUpdate();
        tx2.commit();

        s.close();
        sf.close();
    }
}












