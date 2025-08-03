package controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.dto.Student;

import java.util.ArrayList;
import java.util.Arrays;

public class StudentController {

    static  ObservableList<Student> studentList= FXCollections.observableArrayList(
            Arrays.asList(
                    new Student("S0001", "Jane Doe", 'F', "jane.doe@email.com", "ICD"),
                    new Student("S0002", "John Smith", 'M', "john.smith@email.com", "ICD"),
                    new Student("S0003", "Emily White", 'F', "emily.white@email.com", "ICM"),
                    new Student("S0004", "David Lee", 'M', "david.lee@email.com", "ICM"),
                    new Student("S0005", "Sarah Chen", 'F', "sarah.chen@email.com", "ICP")
            )
    );


    public boolean isAdded(Student student){

        studentList.add(student);
        return true;
    }
    public static String getNextStudentId(){
        if(!studentList.isEmpty()){
            Student lastStudent = studentList.get(studentList.size() - 1);

            if(lastStudent.getStudentId()!=null) {
                String lastStudentId = lastStudent.getStudentId().split("[A-Z]")[1]; // S0001==> 001
                lastStudentId = String.format("S%04d", (Integer.parseInt(lastStudentId) + 1));
                return lastStudentId;
            }

        }

        return "S0001";
    }
    public static ObservableList<Student> getStudentList(){

        return studentList;

    }



}
