package hql.main;

import org.hibernate.Session;
import org.hibernate.Transaction;

import hql.dao.ProductDAO;
import hql.entity.Product;
import hql.util.HibernateUtil;

public class MainApp {

    public static void main(String[] args) {

        // INSERT ADDITIONAL PRODUCTS
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Product("Keyboard","Electronics",1200,10));
        session.save(new Product("Monitor","Electronics",15000,7));
        session.save(new Product("Table","Furniture",7000,3));
        session.save(new Product("Chair","Furniture",3000,8));
        session.save(new Product("Phone","Electronics",25000,15));

        tx.commit();
        session.close();

        // RUN HQL QUERIES
        System.out.println("Sort by price ASC");
        ProductDAO.sortByPriceAsc();

        System.out.println("\nSort by price DESC");
        ProductDAO.sortByPriceDesc();

        System.out.println("\nSort by quantity");
        ProductDAO.sortByQuantity();

        System.out.println("\nFirst 3 products");
        ProductDAO.firstThreeProducts();

        System.out.println("\nCount products");
        ProductDAO.countProducts();

        System.out.println("\nMin and Max price");
        ProductDAO.minMaxPrice();

        System.out.println("\nGroup by description");
        ProductDAO.groupByDescription();

        System.out.println("\nPrice range");
        ProductDAO.priceRange();

        System.out.println("\nLIKE query");
        ProductDAO.likeExample();
    }
}