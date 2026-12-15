package org.example.educationaladministrationsystem.component;

import lombok.RequiredArgsConstructor;
import org.example.educationaladministrationsystem.interceptor.TeacherInterceptor;
import org.example.educationaladministrationsystem.interceptor.LoginInterceptor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Component
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {
    private final LoginInterceptor loginInterceptor;
    private final TeacherInterceptor teacherInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/open/**");

        registry.addInterceptor(teacherInterceptor)
                .addPathPatterns("/api/admin/**");
    }
}
