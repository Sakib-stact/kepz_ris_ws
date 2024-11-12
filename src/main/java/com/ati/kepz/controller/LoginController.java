package com.ati.kepz.controller;

import com.ati.kepz.model.PatientInfo;
import com.ati.kepz.service.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
public class LoginController {
    @Autowired
    private LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }
    @GetMapping("/checkAuthentication")
    public PatientInfo checkAuthentication(@RequestParam(value = "userId")String userId,
                                                 @RequestParam(value = "userPassword")String userPassword){
        PatientInfo patientInfo =loginService.checkAuthentication(userId,userPassword);
        return patientInfo;
    }
    @GetMapping("/updateData")
    public void updateData(@RequestParam(value = "employeeId")String employeeId){
        log.info("UpdateData Controller empId :"+employeeId);
        loginService.updateData(employeeId);
    }
}
