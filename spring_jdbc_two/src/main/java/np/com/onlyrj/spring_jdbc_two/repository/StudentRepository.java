package np.com.onlyrj.spring_jdbc_two.repository;

import np.com.onlyrj.spring_jdbc_two.entity.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    String url = "jdbc:mysql://localhost:3306/onlyrj";
    String username = "root";
    String password = "password";

    private JdbcTemplate jdbcTemplate;
    public StudentRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private StudentRowMapper studentRowMapper = new StudentRowMapper();

    public void createStudent(Student student){
        String sql = """
                        INSERT INTO student(name, email, age)
                        VALUES (?, ?, ?)
                        """;

        int rowAffected = jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getAge()
        );

        if(rowAffected == 1){
            System.out.println("Student Created");
        }
        else {
            System.out.println("Student creation failed");
        }

    }

    public Student getStudentById(Long id){
        String sql = """
                    SELECT id, name, email, age FROM student WHERE id = ?;
                """;
        return jdbcTemplate.queryForObject(sql, studentRowMapper, id);
    }


    public void updateStudent(Student student, Long id){

        String sql = """
                    
                UPDATE student
                SET name = ?,
                    email = ?,
                    age = ?
                WHERE id = ?
                    """;
        int rowAffected =  jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getAge(),
                id);

        if(rowAffected == 1) {
            System.out.println("Update operation successful");
        }
        else {
            System.out.println("Updation failed");
        }
    }

    public void deleteStudentById(Long id){
        String sql = """
            DELETE from student WHERE id = ?
        """;
        int rowAffected = jdbcTemplate.update(sql, id);

        if(rowAffected == 1) {
            System.out.println("Delete operation successful");
        }
        else {
            System.out.println("Deletion failed");
        }
    }


    public List<Student> getAllStudent() {

        String sql = """
            SELECT id, name, email, age FROM student
            """;
        List<Student> studentList = jdbcTemplate
                .query(sql, studentRowMapper);
        return studentList;
    }

}

