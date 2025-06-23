package com.appsoft1.projects.service;

import com.appsoft1.project.model.User;

public interface UserService {
    void signup(User u);
    User login(String un, String psw);
    boolean existsByUsername(String username); // ✅ New method
}
