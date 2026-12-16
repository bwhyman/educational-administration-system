package org.example.educationaladministrationsystem.controller;

import lombok.RequiredArgsConstructor;
import org.example.educationaladministrationsystem.dto.UserInfoDTO;
import org.example.educationaladministrationsystem.service.FoundationService;
import org.example.educationaladministrationsystem.vo.ResultVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/academic/")
@RequiredArgsConstructor
public class AcademicController {
    private final FoundationService foundationService;

    @PostMapping("teachers")
    public ResultVO postTeacher(@RequestBody UserInfoDTO userInfo) {
        // 前端将数据分别封装
        foundationService.addTeacher(userInfo.getUser(), userInfo.getTeacher());
        return ResultVO.ok();
    }
}
