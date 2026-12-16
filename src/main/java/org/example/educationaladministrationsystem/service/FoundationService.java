package org.example.educationaladministrationsystem.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.educationaladministrationsystem.entity.College;
import org.example.educationaladministrationsystem.entity.Teacher;
import org.example.educationaladministrationsystem.entity.User;
import org.example.educationaladministrationsystem.mapper.CollegeMapper;
import org.example.educationaladministrationsystem.mapper.TeacherMapper;
import org.example.educationaladministrationsystem.vo.RoleConst;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class FoundationService {
    private final UserService userService;
    private final TeacherMapper teacherMapper;
    private final CollegeMapper collegeMapper;

    @Transactional
    public void addTeacher(User user, Teacher teacher) {
        user.setRole(RoleConst.TEACHER);
        var u = userService.addUser(user);
        // 共用主键
        teacher.setId(u.getId());
        teacherMapper.insertSelective(teacher);
    }

    @Transactional
    public void addCollege(College college) {
        collegeMapper.insertSelective(college);
    }

}
