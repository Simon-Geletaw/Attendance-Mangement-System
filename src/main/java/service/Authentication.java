package main.java.service;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class Authentication {
    private final StringProperty email = new SimpleStringProperty(this, "email", "");
    private final StringProperty password = new SimpleStringProperty(this, "password", "");
    private UUID user_id;

    public StringProperty emailProperty() {
        return email;
    }
    public String getEmail() {
        return email.get();
    }

    public void setEmail(String email) {
        this.email.set(email);
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public String getPassword() {
        return password.get();
    }

    public void setPassword(String password) {
        this.password.set(password);

    }
    public String getHashedPassword() {
        return BCrypt.hashpw(getPassword(), BCrypt.gensalt());

    }
    public UUID getUserid(){
        return this.user_id;
    }
    public Boolean authentication(Connection conn){
        String query =
                "SELECT * "+
                        "FROM attendance_schema.\"Users\" where email ?" ;
        try{
            System.out.println(conn);
            PreparedStatement statement=conn.prepareStatement(query);
            //statement.setString(1, email.get());
            //statement.setString(1, password.get());
            System.out.println(email.get());
            System.out.println(password.get());
            System.out.println(query);
            System.out.println(conn);
            ResultSet rs = statement.executeQuery();
            if(rs.next()){
                this.user_id= rs.getObject("user_id", UUID.class);
                System.out.println("Connected and found the user");
                return true;

            }
            else{
                return false;

            }
        }
        catch (SQLException e){

        } catch (Exception e) {
            e.printStackTrace();

        }

        return false;
    };

}
