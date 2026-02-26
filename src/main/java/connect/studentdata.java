package main.java.connect;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import main.java.model.Student;
import main.java.model.Teacher;

import javax.lang.model.type.NullType;
import java.sql.*;

public class studentdata {
    private final Connection connection;
    private final Teacher teacher;
    private ObservableList<Student> studentList = FXCollections.observableArrayList();
    private final String sql= """SELECT
    S.FIRST_NAME
            FROM
    ATTENDANCE_SCHEMA."Student" S
    JOIN ATTENDANCE_SCHEMA."course_enrollments" CE ON CE.STUDENT_ID = S.STUDENT_ID
            WHERE
    CE.COURSE_ID IN (
            SELECT
                    COURSE_ID
		FROM
                    ATTENDANCE_SCHEMA."course_teacher"
                    WHERE
                    TEACHER_ID = ?
    );
            """


    public studentdata(Connection connection, Teacher teacher){

        this.connection=connection;
        this.teacher =  teacher;
    }
    public ObservableList<Student> retrive_data(){
        try{
            System.out.println(connection);
            PreparedStatement statement=connection.prepareStatement(sql);
            statement.setString(1, teacher.getCource_id());
            statement.setString(2, teacher.getTeacher_id());
            ResultSet student_data=statement.executeQuery();

                if(student_data.next()){
                     while(student_data.next()){
                          String id = student_data.getString("student_id");
                          String name=student_data.getString("first_name") + " "+student_data.getString("last_name");
                          String email = student_data.getString("email");
                          String department_id = student_data.getString("department_id");
                          int year = student_data.getInt("year");
                          int section = student_data.getInt("section_id");
                          Student student = new Student(name,id,department_id,email,year,section);
                          studentList.add(student);
                     }
                 }
               return studentList;
        }
    catch (SQLException e) {
        throw new RuntimeException(e);
    }
 }

}
