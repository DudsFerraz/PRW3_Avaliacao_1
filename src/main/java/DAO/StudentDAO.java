package DAO;

import Model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.util.List;

public class StudentDAO {
    private final EntityManager em;

    public StudentDAO(EntityManager em) {
        this.em = em;
    }
    public void save(Student student) {
        em.persist(student);
    }

    public List<Student> findAll(){
        String jpql = "SELECT s FROM Student s";
        return em.createQuery(jpql, Student.class).getResultList();
    }


    public Student findByName(String name) {
        String jpql = "SELECT s FROM Student s WHERE s.name = :name";
        Student student;
        try{
            student = em.createQuery(jpql, Student.class).setParameter("name", name).getSingleResult();
        }catch (NoResultException e){
            student = null;
        }

        return student;
    }
    public void delete(Student student) {
        em.remove(student);
    }
}
