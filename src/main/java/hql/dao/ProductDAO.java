package hql.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import hql.entity.Product;
import hql.util.HibernateUtil;

public class ProductDAO {

    // 1. Sort by price ascending
    public static void sortByPriceAsc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }


    // 2. Sort by price descending
    public static void sortByPriceDesc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product ORDER BY price DESC", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }


    // 3. Sort by quantity highest first
    public static void sortByQuantity() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName()+" "+p.getQuantity());
        }

        session.close();
    }


    // 4. Pagination (first 3 products)
    public static void firstThreeProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product", Product.class);

        q.setFirstResult(0);
        q.setMaxResults(3);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName());
        }

        session.close();
    }


    // 5. Count total products
    public static void countProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Long> q = session.createQuery(
                "SELECT COUNT(*) FROM Product", Long.class);

        System.out.println("Total products: " + q.uniqueResult());

        session.close();
    }


    // 6. Min and Max price
    public static void minMaxPrice() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Double> min = session.createQuery(
                "SELECT MIN(price) FROM Product", Double.class);

        Query<Double> max = session.createQuery(
                "SELECT MAX(price) FROM Product", Double.class);

        System.out.println("Min Price: "+min.uniqueResult());
        System.out.println("Max Price: "+max.uniqueResult());

        session.close();
    }


    // 7. Group by description
    public static void groupByDescription() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Object[]> q = session.createQuery(
                "SELECT description, COUNT(*) FROM Product GROUP BY description");

        List<Object[]> list = q.list();

        for(Object[] row : list) {
            System.out.println(row[0] + " : " + row[1]);
        }

        session.close();
    }


    // 8. Price range filter
    public static void priceRange() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product WHERE price BETWEEN 500 AND 60000", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName()+" "+p.getPrice());
        }

        session.close();
    }


    // 9. LIKE query (names starting with L)
    public static void likeExample() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product WHERE name LIKE 'L%'", Product.class);

        List<Product> list = q.list();

        for(Product p : list) {
            System.out.println(p.getName());
        }

        session.close();
    }
}