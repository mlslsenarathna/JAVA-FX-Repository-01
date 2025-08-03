package controller;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextArea;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.dto.Student;

import javax.swing.*;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AddStudentController implements Initializable {


    @FXML
    private Button btnReset;

    @FXML
    private Button btnSubmit;

    @FXML
    private Button btnVeiwDetails;

    @FXML
    private JFXComboBox<String> cmdCourse;

    @FXML
    private JFXRadioButton rdbFemale;

    @FXML
    private JFXRadioButton rdbMale;

    @FXML
    private JFXTextArea txtStudentEmail;

    @FXML
    private TextField txtStudentId;


    @FXML
    private JFXTextArea txtStudentName;

    @FXML
    void btnReset(ActionEvent event) {
        txtStudentEmail.setText("");
        txtStudentId.setText("");
        txtStudentName.setText("");
        rdbFemale.setSelected(false);
        rdbMale.setSelected(false);

    }

    @FXML
    void btnSubmit(ActionEvent event) {
        if(isAllFilled()){
            String studentName=txtStudentName.getText();
            String studentId=txtStudentId.getText();
            String studentEmail=txtStudentEmail.getText();
            char studentGender=getStudentGender();
            String course= (String) String.valueOf(cmdCourse.getValue());
            Student student=new Student(studentId,studentName,studentGender,studentEmail,course);
            StudentController.studentList.add(student);
            txtStudentId.setText(StudentController.getNextStudentId());
            clearForm();
            JOptionPane.showMessageDialog(null,"SuccessFully Submit Addmission Form..!");


        }else{
            JOptionPane.showMessageDialog(null,"Please Check all is Filled complete Before Submit");
        }




    }

    @FXML
    void btnVeiwDetails(ActionEvent event) {
        Stage stage = (Stage) btnVeiwDetails.getScene().getWindow();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/ViewStudentDetails.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    @FXML
    void isFemaleSelected(ActionEvent event) {
        rdbMale.setSelected(false);

    }

    @FXML
    void isMaleSelected(ActionEvent event) {
        rdbFemale.setSelected(false);
    }
    public void clearForm(){
        txtStudentName.setText("");
        txtStudentEmail.setText("");
        rdbFemale.setSelected(false);
        rdbMale.setSelected(false);
        cmdCourse.getSelectionModel().clearSelection();
    }

    public  char getStudentGender(){
        if(rdbFemale.isSelected()){
            return 'F';

        }else {
            return 'M';
        }
    }
    public boolean isCorrectEmail(String checkEmail){
        if(txtStudentName.getText()!=null){
            for(int i=0;i<checkEmail.length();i++){
                if(checkEmail.charAt(i)=='@'){
                    return true;
                }

            }

        }
        JOptionPane.showMessageDialog(null,"Please Check your Email");
        return false;

    }
    public boolean isAllFilled(){
       if(txtStudentId.getText()!=null){
           if(txtStudentName.getText()!=null){
               if(isCorrectEmail(txtStudentEmail.getText())){
                   if(cmdCourse.getSelectionModel().getSelectedIndex()!=-1){
                       if(rdbMale.isSelected() || rdbFemale.isSelected()) {
                           return true;
                       }

                   }
               }
           }

       }
       return false;

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        txtStudentId.setText(StudentController.getNextStudentId());
        ObservableList<String> coursesList = FXCollections.observableArrayList(
                "ICM",
                "ICD",
                "ICP"
        );


       cmdCourse.setItems(coursesList);

    }
}
