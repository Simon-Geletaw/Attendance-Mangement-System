package main.java.service;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import main.java.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class Authentication {
    private final StringProperty email = new SimpleStringProperty(this, "email", "");
    private final StringProperty password = new SimpleStringProperty(this, "password", "");
    private UUID user_id;

    // Email property
    public StringProperty emailProperty() {
        return email;
    }
    public String getEmail() {
        return email.get();
    }
    public void setEmail(String email) {
        this.email.set(email);
    }

    // Password property
    public StringProperty passwordProperty() {
        return password;
    }
    public String getPassword() {
        return password.get();
    }
    public void setPassword(String password) {
        this.password.set(password);
    }

    public UUID getUserid() {
        return this.user_id;
    }

    public Teacher authentication(Connection conn) {
        // Validate email
        if (getEmail() == null || getEmail().isEmpty()) {
            System.out.println("Email cannot be empty");
            return null;
        }

        String userQuery = """
            SELECT * 
            FROM attendance_schema."Users"
            WHERE email = ?
        """;

        String teacherQuery = """
            SELECT c.course_id,
                   t.teacher_id,
                   t.email,
                   u.user_id
            FROM attendance_schema."Users" u
            JOIN attendance_schema."Teacher" t ON t.user_id = u.user_id
            JOIN attendance_schema."course_teacher" c ON t.teacher_id = c.teacher_id
            WHERE u.user_id = ?
        """;

        try (PreparedStatement userStmt = conn.prepareStatement(userQuery)) {
            userStmt.setString(1, getEmail());

            try (ResultSet rs = userStmt.executeQuery()) {
                if (rs.next()) {
                    this.user_id = rs.getObject("user_id", UUID.class);

                    String dbPassword = rs.getString("password");
                    if (!getPassword().equals(dbPassword)) {
                        return null; // Password mismatch
                    }

                    // Fetch teacher info
                    try (PreparedStatement teacherStmt = conn.prepareStatement(teacherQuery)) {
                        teacherStmt.setObject(1, this.user_id);

                        try (ResultSet teacherRs = teacherStmt.executeQuery()) {
                            if (teacherRs.next()) {
                                String courseId = teacherRs.getString("course_id");
                                String teacherId = teacherRs.getString("teacher_id");
                                String email = teacherRs.getString("email");
                                String userId = teacherRs.getString("user_id");

                                Teacher teacher = new Teacher(email, teacherId, userId, courseId);
                                System.out.println("Teacher ID: " + teacher.getTeacher_id());
                                return teacher;
                            } else {
                                Teacher emptyTeacher = new Teacher(null, null, null, null);
                                emptyTeacher.is_student(false);
                                return emptyTeacher;
                            }
                        }
                    }
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
