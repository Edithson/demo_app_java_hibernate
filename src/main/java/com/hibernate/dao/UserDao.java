// src/main/java/com/hibernate/dao/UserDao.java

package com.hibernate.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query; // Pour les requêtes HQL/JPAQL
import com.hibernate.util.HibernateUtil;
import com.hibernate.entities.UserEntity;
import java.util.List;
import java.util.UUID;
import java.util.Optional; // Utilisation de l'Optional pour FindById

public class UserDao {

    // 1. CREATE (Créer un utilisateur)
    public void save(UserEntity user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(user);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // 2a. READ (Lire un seul utilisateur par ID)
    public Optional<UserEntity> findById(UUID id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            UserEntity user = session.find(UserEntity.class, id);
            return Optional.ofNullable(user);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    // 2b. READ ALL (Lire tous les utilisateurs)
    @SuppressWarnings("unchecked")
    public List<UserEntity> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Utilisation d'une requête HQL simple (FROM NomDeLentité)
            Query<UserEntity> query = session.createQuery("FROM UserEntity", UserEntity.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of(); // Retourne une liste vide en cas d'erreur
        }
    }

    // 3. UPDATE (Mettre à jour un utilisateur)
    public void update(UserEntity user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(user); // merge() est plus sûr pour les updates
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    // 4. DELETE (Supprimer un utilisateur)
    public void delete(UUID id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            
            // 1. Charger l'objet par ID
            UserEntity user = session.find(UserEntity.class, id);
            
            // 2. Supprimer l'objet s'il existe
            if (user != null) {
                session.remove(user);
                System.out.println("User with ID: " + id + " has been deleted.");
            }
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}