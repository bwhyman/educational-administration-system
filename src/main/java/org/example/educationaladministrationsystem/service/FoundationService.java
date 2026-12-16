package org.example.educationaladministrationsystem.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.educationaladministrationsystem.entity.Teacher;
import org.example.educationaladministrationsystem.entity.User;
import org.example.educationaladministrationsystem.mapper.TeacherMapper;
import org.example.educationaladministrationsystem.mapper.UserRoleMapper;
import org.example.educationaladministrationsystem.vo.RoleConst;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class FoundationService {
    private final UserService userService;
    private final TeacherMapper teacherMapper;
    private final UserRoleMapper userRoleMapper;

    @Transactional
    public void addTeacher(User user, Teacher teacher) {
        var u = userService.addUser(user, RoleConst.TEACHER);
        // 共用主键
        teacher.setId(u.getId());
        teacherMapper.insertSelective(teacher);
    }

}
