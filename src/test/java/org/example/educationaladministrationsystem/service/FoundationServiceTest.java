package org.example.educationaladministrationsystem.service;

import lombok.extern.slf4j.Slf4j;
import org.example.educationaladministrationsystem.entity.Teacher;
import org.example.educationaladministrationsystem.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class FoundationServiceTest {
    @Autowired
    private FoundationService foundationService;
    @Test
    void addTeacher() {
        var u = User.builder()
                .name("SUN")
                .gender(2)
                .build();
        var t = Teacher.builder()
                .mobile("123456")
                .majorId(654321L)
                .build();
        foundationService.addTeacher(u, t);
    }
}