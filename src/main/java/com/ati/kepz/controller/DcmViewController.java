package com.ati.kepz.controller;

import com.ati.kepz.model.PatientAccessionInfo;
import com.ati.kepz.service.PatientAccessionInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

@RestController
public class DcmViewController {
    private PatientAccessionInfoService patientAccessionInfoService;
    @Autowired
    public DcmViewController(PatientAccessionInfoService patientAccessionInfoService) {
        this.patientAccessionInfoService = patientAccessionInfoService;
    }
    @GetMapping("/DbPacsController")
    public List<PatientAccessionInfo> dbPacs(@RequestParam(value = "AccessionNo") String AccessionNo) throws SQLException {
        List<PatientAccessionInfo> pai=patientAccessionInfoService.DbPacsControllers(AccessionNo);
        return pai;
    }
}
