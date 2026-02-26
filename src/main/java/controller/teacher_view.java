package main.java.controller;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import main.java.connect.studentdata;
import main.java.model.Student;
import main.java.model.Teacher;

import java.sql.Connection;

public class teacher_view {
    private Connection connection;
    private Teacher teacher;
    public void get_data() {
        studentdata stud = new studentdata(connection, teacher);
        ObservableList<Student> fetchedStudents = stud.retrive_data(); // should return ObservableList<Student>
        studentlist.clear();
        studentlist.addAll(fetchedStudents);
    }
    public void set_connection(Connection connection,Teacher teacher){
        this.connection=connection;
        this.teacher=teacher;

        get_data();
    }


    @FXML
    private ComboBox<?> cource_combo_box;

    @FXML
    private TableColumn<Student,String > id_field;

    @FXML
    private TableColumn<Student, String> name_field;

    @FXML
    private ComboBox<?> section_box;

    @FXML
    private TableColumn<?, ?> status_field;

    @FXML
    private TableView<Student> table_view;

    @FXML
    private Label teacher_label_name;

    @FXML
    private ComboBox<?> year_combo_box;
    private ObservableList<Student> studentlist= FXCollections.observableArrayList();


    @FXML
    public void initialize(){
        id_field.setCellValueFactory(cell -> cell.getValue().student_idProperty());
        name_field.setCellValueFactory(cell -> cell.getValue().student_nameProperty());
        table_view.setItems(studentlist);

    }


}
