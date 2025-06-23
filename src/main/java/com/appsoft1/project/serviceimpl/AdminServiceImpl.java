package com.appsoft1.project.serviceimpl;

import org.springframework.stereotype.Service;
import com.appsoft1.projects.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService {

    @Override
    public boolean login(String username, String password) {
        return "admin".equals(username) && "admin123".equals(password);
    }
}
