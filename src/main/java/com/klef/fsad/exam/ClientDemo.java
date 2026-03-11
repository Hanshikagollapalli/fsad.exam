package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{

public static void main(String[] args)
{

SessionFactory sf =
new Configuration().configure().buildSessionFactory();

Session session = sf.openSession();

Transaction t = session.beginTransaction();


// INSERT RECORD
Delivery d1 =
new Delivery(101,"Order1",new Date(),"Delivered","Hyderabad");

session.save(d1);

System.out.println("Record Inserted");


// DELETE USING HQL
Query q =
session.createQuery("delete from Delivery where id=?1");

q.setParameter(1,101);

int result = q.executeUpdate();

System.out.println("Records Deleted : "+result);

t.commit();

session.close();
sf.close();

}

}