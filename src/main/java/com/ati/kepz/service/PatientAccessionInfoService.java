package com.ati.kepz.service;

import com.ati.kepz.model.PatientAccessionInfo;

import java.util.List;

public interface PatientAccessionInfoService {
    List<PatientAccessionInfo> DbPacsControllers(String accessionNo);
}
