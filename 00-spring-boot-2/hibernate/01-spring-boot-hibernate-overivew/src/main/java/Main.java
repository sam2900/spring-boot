import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
//    static void main() {
//        Student s1 = new Student(2,"Thomas",50);
//
//        //create the configuration
//        Configuration cfg = new Configuration();
//
//        //Tell hibernate which classes he needs to map
//        cfg.addAnnotatedClass(Student.class);
//
//        //this loads the xml configuration hibernate.cfg.xml, if different file name, then provide in the ()
//        cfg.configure();
//
//        //create the session factory
//        SessionFactory sfg = cfg.buildSessionFactory();
//
//        //build a session
//        Session session = sfg.openSession();
//
////        //since we are updating, so its a transaction and we have to commit it
////        Transaction transaction = session.beginTransaction();
////
////        //save the object
////        session.persist(s1);
//
//
////        transaction.commit();
//
////        //Fetching records
////        Student s2 = session.find(Student.class,2);
////        System.out.println("Found Student: " + s2);
////
////        //handle null check
//
////        //Update records
////        //create the new object with updated fields
////        Student s3 = new Student(3,"Arthur",61);
////
////        //merge() -> it will first select, to see if data is ther
////        //if present update it, else insert it -- works like saveOrUpdate
////        //also we need transaction, otherwise it will not fire the update or insert query, only select query will be fired
////        Transaction transaction = session.beginTransaction();
////        session.merge(s3);
////
////        transaction.commit();
//
//        //Delete records
//        //first need to fetch and them remove()
//        Transaction transaction = session.beginTransaction();
//        session.remove(session.find(Student.class,3));
//        transaction.commit();
//
//        //close the resources
//        session.close();
//        sfg.close();
//
//    }
    static void main() {


        SessionFactory sf = new Configuration()
                .addAnnotatedClass(Alien.class)
                .configure()
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(new Alien(1,"Sam","Java",new Laptop("Apple","mac",6)));

        transaction.commit();

        session.close();
        sf.close();



    }
}
