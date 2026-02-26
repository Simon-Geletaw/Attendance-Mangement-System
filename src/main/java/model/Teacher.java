package main.java.model;

import javafx.beans.property.SimpleStringProperty;

public class Teacher {
    private final SimpleStringProperty email;
    private final SimpleStringProperty teacher_id;
    private final SimpleStringProperty user_id;
    private final SimpleStringProperty cource_id;
    private  Boolean iscources;

    public Teacher(String email, String teacher_id, String user_id,String cource_id) {
        this.email = new SimpleStringProperty(email);
        this.teacher_id = new SimpleStringProperty(teacher_id);
        this.user_id = new  SimpleStringProperty(user_id);
        this.cource_id=new SimpleStringProperty(cource_id);

    }
    public void is_student(Boolean iscources){
        this.iscources = iscources;
    }


    public String getTeacher_id() {
        return teacher_id.get();
    }

    public SimpleStringProperty teacher_idProperty() {
        return teacher_id;
    }

    public String getEmail() {
        return email.get();
    }

    public SimpleStringProperty emailProperty() {
        return email;
    }

    public String getUser_id() {
        return user_id.get();
    }

    public SimpleStringProperty user_idProperty() {
        return user_id;
    }
    public String getCource_id(){
        return cource_id.get();
    }
    public SimpleStringProperty cource_idProperty(){
        return cource_id;
    }
    public Boolean getHave_student(){
        return iscources;
    }
}
