package com.example.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @GetMapping("/admin/users")
    public String manageUsers() {
        return "Trang quản lý người dùng";
    }

    @GetMapping("/user/profile")
    public String profile() {
        return "Thông tin cá nhân ";
    }

    @GetMapping("/manager/tasks")
    public String manageTasks() {
        return "Trang quản lý công việc";
    }

    @GetMapping("/home")
    public String home() {
        return "Trang chủ";
    }

    @GetMapping("/contact")
    public String contact() {
        return "Trang liên hệ";
    }

    @GetMapping("/403")
    public String accessDenied() {
        return "Truy cập bị từ chối";
    }
}