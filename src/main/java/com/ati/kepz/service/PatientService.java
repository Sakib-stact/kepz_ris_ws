package com.ati.kepz.service;

import com.ati.kepz.model.PatientInfo;

import java.sql.SQLException;
import java.util.List;

public interface PatientService {

    List<PatientInfo> getPatientinfos();

    List<PatientInfo> getSearchinfos(String parameter, String startDate, String endDate);

    List<PatientInfo> getCompleteSearchinfos(String parameter, String startDate, String endDate);

    List<PatientInfo> preparedByInfos();

    List<PatientInfo> finalizedByInfos();

    List<PatientInfo> verifiedByFirstInfos();

    List<PatientInfo> verifiedBySecondInfos();

    PatientInfo patientInfo(String accessionNo);

    PatientInfo reportInfo(String accessionNo);

    List<PatientInfo> finalizedByInfos1(String accessionNo);

    List<PatientInfo> completePatientInfos();

    PatientInfo completeSetPatientInfo(String employeeId, String accessionNo);

    PatientInfo pendingSetPatientInfo(String employeeId, String accessionNo);

    String getPath();

    void saveOrUpdateInfo(String employeeId,String  accessionNo, String voucherNo, String testNo, String testName, String preBy, String fyBy, String vFirstBy, String vSecondBy, String pendingPadb);

    void completeSaveOrUpdateInfo(String employeeId, String accessionNo, String voucherNo, String testNo, String testName, String preBy, String fyBy, String vFirstBy, String vSecondBy, String pendingPadb);
}
