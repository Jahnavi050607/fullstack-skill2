
package com.inventory;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class MainApp {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop","Dell Laptop",65000,10);
        Product p2 = new Product("Phone","Samsung Phone",30000,20);

        session.save(p1);
        session.save(p2);

        tx.commit();
        session.close();

        session = HibernateUtil.getSessionFactory().openSession();
        Product product = session.get(Product.class,1);
        System.out.println("Product Name: "+product.getName());

        Transaction tx2 = session.beginTransaction();
        product.setPrice(60000);
        session.update(product);
        tx2.commit();

        Transaction tx3 = session.beginTransaction();
        Product deleteProduct = session.get(Product.class,2);
        session.delete(deleteProduct);
        tx3.commit();

        session.close();
    }
}
