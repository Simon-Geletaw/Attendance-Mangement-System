package main.java.controller;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.InputMethodEvent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import main.java.model.Teacher;
import main.java.service.Authentication;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

import static main.java.service.DB_Conn.db_connection;

public class login_page {
    public Label erro_label;
    private Connection connection;
    private Stage stage;
    public  void set_stage(Stage stage){
        this.stage=stage;
    }
    public void set_connection(Connection connection){
        this.connection=connection;
    }

    private boolean check_email_validation(TextField email_field){
        String email = email_field.getText();
        if(email.isEmpty()) {
            email_field.getStyleClass().add("error");
            return false;
        }

        else if (!email.matches("^[\\w!#$%&'*+/=?`{|}~^-]+(?:\\.[\\w!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$")) {
        email_field.getStyleClass().add("error");
            return false;
        }
        else{
            email_field.getStyleClass().remove("error");
            return true;
        }
        };
    @FXML
    private boolean check_password_validation(PasswordField password_field){
        if(password_field.getText().isEmpty()){
            password_field.getStyleClass().add("error");
            return false;
        }
        else {
            password_field.getStyleClass().remove("error");
            return true;
        }

    }


    @FXML
    private TextField email_field;

    @FXML
    private Button login;

    @FXML
    private StackPane login_box;

    @FXML
    private BorderPane login_page;

    @FXML
    private ImageView logo;

    @FXML
    private StackPane logo_holder;

    @FXML
    private PasswordField password_field;

    @FXML
    void email_check(InputMethodEvent event) {


    }
    public void db_connection(Connection connection){

    }

    @FXML
    void email_field_key_pressed(KeyEvent event) {

    }

    @FXML
    void login_key_pressed(KeyEvent event) {
        check_email_validation(email_field);

    }

    @FXML
    void login_mouse_clicked(ActionEvent event) throws IOException {
        Authentication auth = new Authentication();
       if(check_email_validation(email_field)&check_password_validation(password_field)){
           auth.emailProperty().bindBidirectional(email_field.textProperty());
           auth.passwordProperty().bindBidirectional(password_field.textProperty());
           Teacher teaches = auth.authentication(connection);
            if(teaches.getTeacher_id()!=null){
                email_field.getStyleClass().remove(".error");
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/teacher_attendance.fxml"));
                Parent root = loader.load();
                teacher_view controller_teacher = loader.getController();
                controller_teacher.set_connection(connection,teaches);
               Scene teacher_scene= new Scene(root);
                stage.setScene(teacher_scene);
                System.out.println(stage.getWidth());
                stage.setMaximized(true);
                stage.show();
             }
            else{
                erro_label.setDisable(false);
            }



           }
            else{
                email_field.getStyleClass().add(".error");


            }

       }




    @FXML
    void password_key_pressed(KeyEvent event) {
        if(event.getCode()== KeyCode.ENTER){
            check_email_validation(email_field);
            check_password_validation(password_field);
        }

    }}




