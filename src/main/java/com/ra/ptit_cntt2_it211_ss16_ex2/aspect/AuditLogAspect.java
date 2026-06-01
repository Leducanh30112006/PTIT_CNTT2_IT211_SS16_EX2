package com.ra.ptit_cntt2_it211_ss16_ex2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditLogAspect {


    @After("execution(* com.ra.ptit_cntt2_it211_ss16_ex2.controller.EmployeeController.getAllEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String username = "Anonymous";
        if (SecurityContextHolder.getContext().getAuthentication() != null) {
            username = SecurityContextHolder.getContext().getAuthentication().getName();
        }

        LocalDateTime now = LocalDateTime.now();
        System.out.println(String.format("[AUDIT LOG] Tài khoản '%s' đã gọi hàm '%s' vào lúc %s",
                username, methodName, now));
    }
}