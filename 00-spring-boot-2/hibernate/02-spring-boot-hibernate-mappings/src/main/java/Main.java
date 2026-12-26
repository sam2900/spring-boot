import manyToOne.Alien;
import manyToOne.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    static void main() {
        //configuration
        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .addAnnotatedClass(Laptop.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

//
//        //oneToOne mapping
//        //we need to persist both objects, laptop and alien, and sequence will be parent table first and then child table
//        Laptop l1 = new Laptop(101,"Apple","Mac",6);
//        oneToOne.Alien alien = new oneToOne.Alien(1,"Saksham","java", l1);
//
//        //OneToMany or ManyToOne
//        Laptop l1 = new Laptop(101,"Apple","Mac",6);
//        Laptop l2 = new Laptop(102,"Asus","Rog",16);
//        Alien alien = new Alien(1,"Saksham","java", Arrays.asList(l1,l2));
//
//        l1.setAlien(alien);
//        l2.setAlien(alien);

//        //many to many
//        Laptop l1 = new Laptop(101,"Apple","Mac",6);
//        Laptop l2 = new Laptop(102,"Asus","Rog",16);
//        Laptop l3 = new Laptop(103,"Dell","XPS",32);
//        Alien alien1 = new Alien(1,"Saksham","Java", Arrays.asList(l1,l2));
//        Alien alien2 = new Alien(2,"Thomas","Go", Arrays.asList(l2,l3));
//        Alien alien3 = new Alien(3,"Arthur","Python", Arrays.asList(l1));
//
//        l1.setAliens(Arrays.asList(alien1,alien3));
//        l2.setAliens(Arrays.asList(alien1,alien2));
//        l3.setAliens(Arrays.asList(alien2));

        //eager & lazy loading
        Laptop l1 = new Laptop(101,"Apple","Mac",6);
        Laptop l2 = new Laptop(102,"Asus","Rog",16);
        Laptop l3 = new Laptop(103,"Dell","XPS",32);
        Alien alien1 = new Alien(1,"Saksham","Java", Arrays.asList(l1,l2));
        Alien alien2 = new Alien(2,"Thomas","Go", Arrays.asList(l3));


        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(alien1);
        session.persist(alien2);
//        session.persist(alien3);

        //now this will not fire the select query because of caching in the same session
//        Alien a1 = session.find(Alien.class,2);

        transaction.commit();
        //closing config
        session.close();

        Session session1 = sf.openSession();
        //this fires the select query since it's in a different session
        Alien a1 = session1.find(Alien.class,2);
        /*
        Now Alien has a collection in the entity for laptops, so since we are not using the fetched data or printing it, it's in lazy fetch mode
        meaning it will fire the select query for alien table not for laptop table

        but if we are using it, it's going to fire it

        to change this we can add property into the annotation of OneToMany in alien
        OneToMany(fetch = FetchType.EAGER)
        now with this, even if we don't print or use that fetched record, it will fire full select command
         */
        session1.close();
        sf.close();
    }
}
