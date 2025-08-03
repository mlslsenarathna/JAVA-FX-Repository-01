package controller;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.dto.Student;

import java.net.URL;
import java.util.ResourceBundle;

public class ViewStudentFormController implements Initializable {

    @FXML
    private Button btnBack;

    @FXML
    private Button btnExit;

    @FXML
    private TableColumn<?, ?> colStudentCourse;

    @FXML
    private TableColumn<?, ?> colStudentEmail;

    @FXML
    private TableColumn<?, ?> colStudentId;

    @FXML
    private TableColumn<?, ?> colStudentName;

    @FXML
    void btnBack(ActionEvent event) {

    }

    @FXML
    void btnExit(ActionEvent event) {

    }

    @FXML
    private TableColumn<?, ?> colStudentGender;

    @FXML
    private TableView<Student> tblStudentIfo;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
            colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
            colStudentName.setCellValueFactory(new PropertyValueFactory<>("name"));
            colStudentGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
            colStudentEmail.setCellValueFactory(new PropertyValueFactory<>("Email"));
            colStudentCourse.setCellValueFactory(new PropertyValueFactory<>("course"));

        ObservableList<Student> studentList=StudentController.getStudentList();
          tblStudentIfo.setItems(studentList);
    }
}
