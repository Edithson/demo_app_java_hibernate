package com.hibernate.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.hibernate.entities.UserEntity;

public class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            // Créer la SessionFactory à partir du hibernate.cfg.xml
            Configuration configuration = new Configuration();
            
            // IMPORTANT : Ajouter TOUTES les entités annotées ici
            configuration.addAnnotatedClass(UserEntity.class); 
            // Si vous avez utilisé .addPackage("entities") dans l'ancienne Main, utilisez-le ici :
            // configuration.addPackage("entities");
            
            return configuration.configure().buildSessionFactory();
            
        } catch (Exception ex) {
            // Loggez l'exception si possible
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }

    public static void shutdown() {
        // Ferme les caches et les connexions
        getSessionFactory().close();
    }
}