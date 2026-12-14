package com.telesko.DemoHib;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.BootstrapServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Alien a1 = new Alien();
        a1.setAlienId(101);
        a1.setClour("green");
        
        
        
        Configuration con = new Configuration().configure().addAnnotatedClass(Alien.class);
        
     //   ServiceRegistry reg = new BootstrapServiceRegistryBuilder() 
        
        SessionFactory sf = con.buildSessionFactory();
        
        Session session = sf.openSession();
        
        
    }
}
