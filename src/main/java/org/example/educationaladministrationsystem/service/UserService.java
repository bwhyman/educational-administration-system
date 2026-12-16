package org.example.educationaladministrationsystem.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.educationaladministrationsystem.entity.User;
import org.example.educationaladministrationsystem.mapper.TeacherMapper;
import org.example.educationaladministrationsystem.mapper.UserMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Slf4j
@AllArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final TeacherMapper teacherMapper;
    private final PasswordEncoder encoder;

    @Transactional
    public User addUser(User user) {
        var accountSeq = userMapper.next();
        var year = LocalDate.now().getYear();
        var gender = user.getGender();
        String account = year + "" + gender + accountSeq;
        user.setAccount(account);
        user.setPassword(encoder.encode(account));
        userMapper.insertSelective(user);
        return user;
    }


}
