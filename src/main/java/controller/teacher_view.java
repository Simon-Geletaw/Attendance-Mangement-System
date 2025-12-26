package main.java.controller;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class teacher_view {

    @FXML
    private ComboBox<?> cource_combo_box;

    @FXML
    private TableColumn<?, ?> id_field;

    @FXML
    private TableColumn<?, ?> name_field;

    @FXML
    private ComboBox<?> section_box;

    @FXML
    private TableColumn<?, ?> status_field;

    @FXML
    private TableView<?> table_view;

    @FXML
    private Label teacher_label_name;

    @FXML
    private ComboBox<?> year_combo_box;

}
