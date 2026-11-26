package np.com.onlyrj.spring_jdbc.service;

import np.com.onlyrj.spring_jdbc.entity.Student;
import np.com.onlyrj.spring_jdbc.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student) {
        studentRepository.createStudent(student);
    }

    public Student getStudentById(Long id) {
        Student student = studentRepository.getStudentById(id);
        return student;
    }

    public void updateStudent(Student student, Long id) {
        studentRepository.updateStudent(student, id);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteStudentById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.getAllStudent();
    }
}
