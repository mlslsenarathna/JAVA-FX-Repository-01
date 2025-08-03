package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import javax.swing.*;
import java.io.IOException;

public class LogInFormController {


    @FXML
    private Button btnExit;

    @FXML
    private Button btnLogIn;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUserName;

    @FXML
    void btnExit(ActionEvent event) {



    }

    @FXML
    void btnLogIn(ActionEvent event){
    if(isAllFilled()){
        if(isCorrectInfo()){
            Stage stage = (Stage) btnLogIn.getScene().getWindow();
            try {
                stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/AddStudentForm.fxml"))));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }else{
        setClearFrom();
        JOptionPane.showMessageDialog(null,"Please Check all is Filled complete Before Submit");

    }

    }
    public void setClearFrom(){
        txtPassword.setText("");
        txtUserName.setText("");
    }
    public boolean isCorrectInfo(){
        String userName="admin";
        String passWord="12345";
        if(userName.equals(txtUserName.getText())){
            if(passWord.equals(txtPassword.getText())){
                return true;
            }else{
                JOptionPane.showMessageDialog(null,"Please Check Password....");
                txtPassword.setText("");
                return false;
            }
        }else{
            JOptionPane.showMessageDialog(null,"Please Check UserName....");
            txtUserName.setText("");
            return false;
        }
    }


    public boolean isAllFilled(){
        if(txtUserName.getText()!=null){
            if(txtPassword.getText()!=null){
                return true;
            }
        }

        return false;
    }

}
