package hsf301.fe.repository;

import hsf301.fe.dao.StudentDAO;
import hsf301.fe.pojo.Student;

import java.util.List;

public class StudentRepository implements IStudentRepository
{
    private StudentDAO studentDAO = null;

    public StudentRepository(String fileConfig)
    {
        studentDAO = new StudentDAO(fileConfig);
    }

    @Override
    public void save(Student student)
    {
        studentDAO.save(student);
    }

    @Override
    public List<Student> findAll()
    {
        return studentDAO.getStudents();
    }

    @Override
    public void delete(Long studentID)
    {
        studentDAO.delete(studentID);
    }

    @Override
    public Student findById(Long studentID)
    {
        return studentDAO.findById(studentID);
    }

    @Override
    public void update(Student student)
    {
        studentDAO.update(student);
    }

}