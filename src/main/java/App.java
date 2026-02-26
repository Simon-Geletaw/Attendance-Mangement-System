package main.java;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

import main.java.controller.login_page;
import main.java.controller.teacher_view;
import main.java.service.DB_Conn;
import java.sql.Connection;
import java.sql.SQLException;

import static main.java.service.DB_Conn.db_connection;

public class App extends Application {
    private Connection connection;
    @Override
    public void init(){
        try{
            connection = db_connection();
        }
        catch (SQLException e){
            System.out.println("cant connect to db");
        }
        catch (ClassNotFoundException e){
            System.out.println("error");
        }
        catch (Exception e){
            e.fillInStackTrace();
        }
    }
    @Override
    public void start(Stage stage) throws IOException {
        System.out.println(getClass().getResource("/main/resources/fxml/login.fxml"));
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/main/resources/fxml/login.fxml"));
        Parent root = loader.load();
        login_page controller = loader.getController();
        controller.set_connection(connection);
        controller.set_stage(stage);
        Scene scene = new Scene(root);
        stage.setTitle("University Attendance Management");
        stage.setMinWidth(600);
        stage.setMinHeight(400);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
    public static void main(String[] args) {

        launch(args);
    }
}
