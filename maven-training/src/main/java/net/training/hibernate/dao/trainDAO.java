package net.training.hibernate.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import net.training.hibernate.util.sql;
import net.training.hibernate.model.*;
public class trainDAO { 

    public train saveStudent(train student) {
        Transaction transaction = null;
        try (Session session = sql.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return student;
    }

    public train getStudentById(Integer id) {
        try (Session session = sql.getSessionFactory().openSession()) {
            return session.get(train.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<train> getAllStudents() {
        try (Session session = sql.getSessionFactory().openSession()) {
            return session.createQuery("from train", train.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateStudent(train student) {
        Transaction transaction = null;
        try (Session session = sql.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(student);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    public void deleteStudent(Integer id) {
        Transaction transaction = null;
        try (Session session = sql.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            train student = session.get(train.class, id);
            if (student != null) {
                session.delete(student);
            } else {
                System.out.println("Student with ID " + id + " not found.");
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
