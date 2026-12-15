package org.example.educationaladministrationsystem.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.educationaladministrationsystem.exception.Code;
import org.example.educationaladministrationsystem.exception.XException;
import org.example.educationaladministrationsystem.vo.RequestAttributeConst;
import org.example.educationaladministrationsystem.vo.RoleConst;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TeacherInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        var role = request.getAttribute(RequestAttributeConst.ROLE);
        if(!RoleConst.TEACHER.equals(role)) {
            throw XException.builder().code(Code.FORBIDDEN).build();
        }
        return true;
    }
}
