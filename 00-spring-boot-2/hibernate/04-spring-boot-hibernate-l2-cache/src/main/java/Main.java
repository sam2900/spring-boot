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

        //here the query will be fired only once as L1 cache is by default implemented in the same session
        Laptop l1 = session.find(Laptop.class,101);
        System.out.println(l1);
        Laptop l2 = session.find(Laptop.class,101);
        System.out.println(l2);
        //closing config
        session.close();

        //if we fetch the same record in another session, the query will be fired
        Session s2 = sf.openSession();
        Laptop l3 = s2.find(Laptop.class,101);
        System.out.println(l3);
        s2.close();

        sf.close();
    }
}
