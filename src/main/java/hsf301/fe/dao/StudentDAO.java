package hsf301.fe.dao;

import hsf301.fe.pojo.Student;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import java.util.List;

public class StudentDAO {

    private static EntityManager em ;
    private static EntityManagerFactory emf ;

    public StudentDAO(String persistenceName) {}

    public void save(Student student) {
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            em.merge(student);
            em.getTransaction().commit();

        }catch (Exception ex){
            em.getTransaction().rollback();
            System.out.println("Error"+ex.getMessage());
        }finally {
            em.close();
        }
    }

    public List<Student> getStudents() {
        List<Student> students = null;
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            students = em.createQuery("select s from Student s", Student.class).getResultList();

        }catch (Exception ex){
            System.out.println("Error"+ex.getMessage());
        }finally {
            em.close();
        }
        return students;
    }
    public void delete(Long studentID) {
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            Student s = em.find(Student.class, studentID);
            em.remove(s);
            em.getTransaction().commit();

        }catch (Exception ex){
            System.out.println("Error"+ex.getMessage());
        }finally {
            em.close();
        }
    }

    public Student findById(Long studentID) {
        Student student = null;
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            student = em.find(Student.class, studentID);

        }catch (Exception ex){
            System.out.println("Error"+ex.getMessage());
        }finally {
            em.close();
        }
        return student;
    }

    public void update(Student student) {
        try{
            em = emf.createEntityManager();
            em.getTransaction().begin();
            Student s = em.find(Student.class, student.getId());
            if(s!=null){
                s.setFirstName(student.getFirstName());
                s.setLastName(student.getLastName());
                s.setMarks(student.getMarks());
                em.getTransaction().commit();
            }
        }catch(Exception ex){
            System.out.println("Error"+ex.getMessage());
        }finally {
            em.close();
        }
    }
}
