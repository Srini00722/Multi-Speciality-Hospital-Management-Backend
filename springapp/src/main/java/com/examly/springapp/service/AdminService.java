package com.examly.springapp.service;

import com.examly.springapp.model.Patient;
import java.util.List;

public interface AdminService {
    List<Patient> getAllPatients();
}