package com.ati.kepz.service;

import com.ati.kepz.model.PatientInfo;

public interface LoginService {
    PatientInfo checkAuthentication(String userId, String userPassword);

    void updateData(String employeeId);
}
