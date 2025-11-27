// src/main/java/com/hibernate/Main.java

package com.hibernate;

import com.hibernate.dao.UserDao;
import com.hibernate.entities.UserEntity;
import com.hibernate.util.HibernateUtil;
import java.util.List;
import java.util.Optional;

public class Main {
    
    public static void main(String[] args) {
        
        UserDao userDao = new UserDao();
        UserEntity createdUser = null; // Utilisé pour stocker l'utilisateur créé
        
        System.out.println("=== DÉMONSTRATION CRUD COMMENCÉE ===");

        try {
            System.out.println("\n[R] Lecture de TOUS les utilisateurs enregistrés :");
            List<UserEntity> allUsers = userDao.findAll();
            if (allUsers.isEmpty()) {
                System.out.println("   -> Aucune donnée trouvée.");
            } else {
                allUsers.forEach(user -> System.out.println("   -> " + user.getUsername() + " | " + user.getEmail()));
            }
        } catch (Exception e) {
            System.err.println("❌ Une erreur irrécupérable est survenue lors du CRUD.");
            e.printStackTrace();
        } finally {
            // 5. Fermer la SessionFactory à la fin
            HibernateUtil.shutdown();
            System.out.println("\n=== DÉMONSTRATION CRUD TERMINÉE ===");
        }
    }
}