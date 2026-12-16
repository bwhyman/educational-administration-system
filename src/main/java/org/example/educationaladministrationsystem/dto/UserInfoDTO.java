package org.example.educationaladministrationsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.educationaladministrationsystem.entity.Student;
import org.example.educationaladministrationsystem.entity.Teacher;
import org.example.educationaladministrationsystem.entity.User;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoDTO {
    private User user;
    private Teacher teacher;
    private Student student;
}
