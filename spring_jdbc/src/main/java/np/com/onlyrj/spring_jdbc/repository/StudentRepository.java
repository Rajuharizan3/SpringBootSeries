package np.com.onlyrj.spring_jdbc.repository;


import np.com.onlyrj.spring_jdbc.entity.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    private

    String url = "jdbc:mysql://localhost:3306/onlyrj";
    String username = "root";
    String password = "password";

    public void createStudent(Student student){
        String sql = """
                        INSERT INTO student(name, email, age)
                        VALUES (?, ?, ?)
                        """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);

                ){

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected == 1){
                System.out.println("Student Created");
            }
            else {
                System.out.println("Student creation failed");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }

    }

    public Student getStudentById(Long id){

        String sql = """
                    SELECT id, name, email, age FROM student WHERE id = ?;
                """;

        Student student = null;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ){

            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                student = mapToStudent(resultSet);
                System.out.println(student);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }

        return student;
    }


    public void updateStudent(Student student, Long id){

        String sql = """
                    
                UPDATE student
                SET name = ?,
                    email = ?,
                    age = ?
                WHERE id = ?
                    """;

        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ){

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowAffected =  preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Update operation successful");
            }
            else {
                System.out.println("Updation failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteStudentById(Long id){
        String sql = """
            DELETE from student WHERE id = ?
        """;
        try(
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement =
                        connection.prepareStatement(sql);
        ) {

            preparedStatement.setLong(1, id);

            int rowAffected = preparedStatement.executeUpdate();

            if(rowAffected == 1) {
                System.out.println("Delete operation successful");
            }
            else {
                System.out.println("Deletion failed");
            }
        }
        catch(SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }
    }


    public List<Student> getAllStudent() {

        String sql = """
            SELECT id, name, email, age FROM student
            """;

        List<Student> studentList = new ArrayList<>();

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet resultSet = preparedStatement.executeQuery()
        ) {

            while (resultSet.next()) {
                Student student = mapToStudent(resultSet);
                studentList.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Database connection failed");
            e.printStackTrace();
        }

        return studentList;
    }



    private Student mapToStudent(ResultSet resultSet) throws SQLException{
        Student student = new Student();
        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        return student;
    }
}
