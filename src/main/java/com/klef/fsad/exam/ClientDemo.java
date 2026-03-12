package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();
Transaction tx = session.beginTransaction();

CustomerAccount c = new CustomerAccount();
c.setName("Narasaiah");
c.setDescription("Savings Account");
c.setDate(new Date());
c.setStatus("Active");

session.save(c);

CustomerAccount c1 = session.get(CustomerAccount.class,1);
if(c1!=null){
c1.setStatus("Inactive");
session.update(c1);
}

tx.commit();
session.close();
sf.close();
}
}
