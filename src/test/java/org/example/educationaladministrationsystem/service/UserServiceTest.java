package org.example.educationaladministrationsystem.service;

import lombok.extern.slf4j.Slf4j;
import org.example.educationaladministrationsystem.entity.Teacher;
import org.example.educationaladministrationsystem.entity.User;
import org.example.educationaladministrationsystem.vo.RoleConst;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
@Slf4j
class UserServiceTest {
    @Autowired
    private UserService userService;
    @Test
    void addUser() {
        var u = User.builder()
                .name("BO")
                .gender(1)
                .role(RoleConst.TEACHER)
                .build();
        userService.addUser(u);
    }


}