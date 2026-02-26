package main.java.model;
import java.lang.String;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class Student extends SimpleStringProperty{
    private final SimpleStringProperty student_name;
    private final SimpleStringProperty student_id;
    private final SimpleIntegerProperty year;
    private final SimpleStringProperty department_id;
    private final SimpleStringProperty email;
    private final  SimpleIntegerProperty section;
    public Student (String student_name,String student_id,String department_id, String email,int year,int section){
        this.student_name=new SimpleStringProperty(student_name);
        this.student_id=new SimpleStringProperty(student_id);
        this.year=new SimpleIntegerProperty(year);
        this.department_id=new SimpleStringProperty(department_id);
        this.email=new SimpleStringProperty(email);
        this.section=new SimpleIntegerProperty(section);
    }
    public String getStudent_name() {
        return student_name.get();
    }

    public SimpleStringProperty student_nameProperty() {
        return student_name;
    }

    public String getStudent_id() {
        return student_id.get();
    }

    public SimpleStringProperty student_idProperty() {
        return student_id;
    }

    public int getYear() {
        return year.get();
    }

    public SimpleIntegerProperty yearProperty() {
        return year;
    }

    public String getDepartment_id() {
        return department_id.get();
    }

    public SimpleStringProperty department_idProperty() {
        return department_id;
    }

    public String getEmail() {
        return email.get();
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public int getSection() {
        return section.get();
    }

    public SimpleIntegerProperty sectionProperty() {
        return section;
    }
}
