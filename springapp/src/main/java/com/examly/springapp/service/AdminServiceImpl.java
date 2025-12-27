package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import com.examly.springapp.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminRepository adminRepository;

    @Override
    public List<Patient> getAllPatients() {
        return adminRepository.findAll();
    }
}