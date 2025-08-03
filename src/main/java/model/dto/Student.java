package model.dto;

import lombok.*;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Student {
    private String studentId;
    private String name;
    private char gender;
    private String Email;
    private String course;
}
