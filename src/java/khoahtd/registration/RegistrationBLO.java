/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package khoahtd.registration;

import java.sql.Blob;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.Query;
import khoahtd.controller.Registration;

/**
 *
 * @author Dang Khoa
 */
public class RegistrationBLO {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("SE193627_JPAPU");

    public void persist(Object object) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(object);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
    
    public Registration checkLogin (String username, String password) throws NoResultException{
        EntityManager em = emf.createEntityManager();
        String jpql = "Select r "
                + "From Registration r "
                + "Where r.username = :username "
                + "And r.password = :password";
        Registration result = null;
        
        try {
            Query query = em.createQuery(jpql);
            query.setParameter("username", username);
            query.setParameter("password", password);
            result = (Registration) query.getSingleResult();
        } finally {
            em.close();
        }
        return result;
    }
    
    public List<Registration> searchLastname(String searchValue) {
        EntityManager em = emf.createEntityManager();
        String jpql = "Select r "
                + "From Registration r "
                + "Where r.lastname Like :lastname";
        List<Registration> result = null;
        
        try {
            Query query = em.createQuery(jpql);
            query.setParameter("lastname", "%"+searchValue+"%");
            result = query.getResultList();
        } finally {
            em.close();
        }
        return result;
    }
    
    public boolean deleteAccount(String username) {
        boolean result = false;
        EntityManager em = emf.createEntityManager();
        Registration reg = em.find(Registration.class, username);
        try {
            if (reg != null) {
                em.getTransaction().begin();
                em.remove(reg);
                em.getTransaction().commit();
                result = true;
            }
        } finally {
            em.close();
        }
        return result;
    }
    
    public boolean updateAccount(String username, String password, boolean role) {
        boolean result = false;
        EntityManager em = emf.createEntityManager();
        try {
            Registration reg = em.find(Registration.class, username);
            if (reg != null) {
                reg.setPassword(password);
                reg.setIsAdmin(role);
                em.getTransaction().begin();
                em.merge(reg);
                em.getTransaction().commit();
                result = true;
            }
        } finally {
            em.close();
        }
        return result;
    }
    
    public boolean createAccount(Registration newAccount) {
        boolean result = false;
        EntityManager em = emf.createEntityManager();
        try {
            Registration reg = em.find(Registration.class, newAccount.getUsername());
            if (reg == null) {
                em.getTransaction().begin();
                this.persist(newAccount);
                em.getTransaction().commit();
                result = true;
            }
        } finally {
            em.close();
        }
        return result;
    }
    
}
