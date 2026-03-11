package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

public class ClientDemo 
{
public static void main(String[] args) 
{

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Scanner sc = new Scanner(System.in);

Transaction tx = session.beginTransaction();

Product p = new Product();

System.out.println("Enter Product Name:");
p.setName(sc.nextLine());

System.out.println("Enter Description:");
p.setDescription(sc.nextLine());

System.out.println("Enter Date:");
p.setDate(sc.nextLine());

System.out.println("Enter Status:");
p.setStatus(sc.nextLine());

session.save(p);

tx.commit();

System.out.println("Product Inserted Successfully");

System.out.println("Enter Product ID to Delete:");
int id = sc.nextInt();

Transaction tx2 = session.beginTransaction();

Product p2 = session.get(Product.class, id);

if(p2!=null)
{
session.delete(p2);
System.out.println("Product Deleted Successfully");
}
else
{
System.out.println("Product Not Found");
}

tx2.commit();

session.close();
sf.close();

}
}