package dataAccessObject;

import entities.Student;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class StudentDao {

    private HibernateTemplate hibernateTemplate;
    // create data

    @Transactional
    public int insert(Student student) {

        Integer i = (Integer) hibernateTemplate.save(student);

        return i;
    }
    // single data read
@Transactional
    public Student getStudent(int id){
        Student student = this.hibernateTemplate.get(Student.class, id);
        return student;
    }
    // multiple data read
    @Transactional
    public List<Student> getAllStudents(){
        List<Student> students = this.hibernateTemplate.loadAll(Student.class);
        return students;
    }
    // delete the data
    @Transactional
    public void delete(int id){
       Student student = this.hibernateTemplate.get(Student.class, id);
       this.hibernateTemplate.delete(student);

    }
    // updating the data
    @Transactional
    public void update(Student student){

        this.hibernateTemplate.update(student);
    }

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }
}