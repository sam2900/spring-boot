import oneToOne.Alien;
import oneToOne.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Arrays;
import java.util.List;

public class Main {
    static void main() {
        //configuration
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        //Fetch using HQL
        //first we need to create the query
//        Query query = session.createQuery("From Laptop where ram=32", Laptop.class);

//        //Parameters
//        String brand="Dell";
//        Query query = session.createQuery("select brand, model From Laptop where brand like ?1", Object.class);
//        query.setParameter(1,brand);
//
//        List<Object[]> laptops = query.getResultList();
////        System.out.println(laptops);
////        for(Laptop l:laptops){
////            System.out.println(l);
////        }
//        for(Object[] d : laptops){
//            System.out.println(d[0]);
//        }

        //get() / find() vs Load() / getReference()

        //find() - kind of like eager fetching
//        Laptop l1 = session.find(Laptop.class,102);
//        System.out.println(l1);

        //this is lazy loading, if we dont use the result
        Laptop l1 = session.getReference(Laptop.class,102);
        System.out.println(l1);

        //closing config
        session.close();

        sf.close();
    }
}
