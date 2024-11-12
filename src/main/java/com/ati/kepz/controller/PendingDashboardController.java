package com.ati.kepz.controller;

import com.ati.kepz.model.PatientInfo;
import com.ati.kepz.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class PendingDashboardController {
    @Autowired
    private PatientService patientService;
    public PendingDashboardController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/patientInfos")
    public List<PatientInfo> getPatientinfos(){
        List<PatientInfo> patientInfos=patientService.getPatientinfos();
        return patientInfos;
    }
    @GetMapping("/searchpatientInfos")
    public List<PatientInfo> searchpatientInfo(@RequestParam(value = "parameter")String parameter,
                                               @RequestParam(value = "startDate")@DateTimeFormat(pattern = "dd-MM-RRRR")String startDate,
                                               @RequestParam(value = "endDate")@DateTimeFormat(pattern = "dd-MM-RRRR")String endDate){
        log.info("Start date : "+startDate);
        log.info("End Date : "+endDate);
        log.info("Parameter : "+parameter);
        List<PatientInfo> searchPatient=patientService.getSearchinfos(parameter,startDate,endDate);
        return searchPatient;
    }
    @GetMapping("/completeSearchpatientInfos")
    public List<PatientInfo> completeSearchPatientInfos(@RequestParam(value = "parameter")String parameter,
                                                        @RequestParam(value = "startDate")@DateTimeFormat(pattern = "dd-MM-RRRR")String startDate,
                                                        @RequestParam(value = "endDate")@DateTimeFormat(pattern = "dd-MM-RRRR")String endDate){
        List<PatientInfo> searchPatient=patientService.getCompleteSearchinfos(parameter,startDate,endDate);
        return searchPatient;
    }
    @GetMapping("/preparedByInfos")
    public List<PatientInfo> preparedByInfos(){
        List<PatientInfo> list=patientService.preparedByInfos();
        return list;
    }
    @GetMapping("/finalizedByInfos")
    public List<PatientInfo> finalizedByInfos(){
        List<PatientInfo> list=patientService.finalizedByInfos();
        return list;
    }
    @GetMapping("/verifiedByFirstInfos")
    public List<PatientInfo> verifiedByFirstInfos(){
        List<PatientInfo> list=patientService.verifiedByFirstInfos();
        return list;
    }
    @GetMapping("/verifiedBySecondInfos")
    public List<PatientInfo> verifiedBySecondInfos(){
        List<PatientInfo> list=patientService.verifiedBySecondInfos();
        return list;
    }
    @GetMapping("/patientInfo")
    public PatientInfo patientInfo(@RequestParam(value = "accessionNo")String accessionNo){
        PatientInfo patientInfo=patientService.patientInfo(accessionNo);
        if (patientInfo!=null){
            log.info("The patient info method is called accNo "+accessionNo);
        }
        return patientInfo;
    }
    @GetMapping("/reportInfo")
    public PatientInfo reportInfo(@RequestParam(value = "accessionNo")String accessionNo){
        PatientInfo patientInfo=patientService.reportInfo(accessionNo);
        return patientInfo;
    }
    @GetMapping("/finalizedByInfos1")
    public List<PatientInfo> finalizedByInfos1(@RequestParam(value = "accessionNo")String accessionNo){
        List<PatientInfo> list=patientService.finalizedByInfos1(accessionNo);
        return list;
    }
    @GetMapping("/completePatientInfos")
    public List<PatientInfo> completePatientInfos(){
        List<PatientInfo> list=patientService.completePatientInfos();
        return list;
    }
    @GetMapping("/completeSetPatientInfo")
    public PatientInfo setPatientInformation(@RequestParam(value = "employeeId") String employeeId,
                                             @RequestParam(value = "accessionNo") String accessionNo){
        PatientInfo patientInfo=patientService.completeSetPatientInfo(employeeId,accessionNo);
        return patientInfo;
    }
    @GetMapping("/pendingSetPatientInfo")
    public PatientInfo PendingsetPatientInfo(@RequestParam(value = "employeeId") String employeeId,
                                             @RequestParam(value = "accessionNo") String accessionNo){
        PatientInfo patientInfo=patientService.pendingSetPatientInfo(employeeId,accessionNo);
        return patientInfo;
    }
    @GetMapping("/getPath")
    public String path(){
        String path=patientService.getPath();
        return path;
    }
    @GetMapping("/saveOrUpdateInfo")
    public void saveOrUpdate(@RequestParam(value = "employeeId")String employeeId,
                             @RequestParam(value = "accessionNo")String accessionNo,
                             @RequestParam(value = "voucherNo")String voucherNo,
                             @RequestParam(value = "testNo")String testNo,
                             @RequestParam(value = "testName")String testName,
                             @RequestParam(value = "preBy")String preBy,
                             @RequestParam(value = "fyBy")String fyBy,
                             @RequestParam(value = "vFirstBy")String vFirstBy,
                             @RequestParam(value = "vSecondBy")String vSecondBy,
                             @RequestParam(value = "pendingPadb")String pendingPadb)
                             {

                                 log.info("Save Method is called ! : "+employeeId+", "+accessionNo+", "+voucherNo+", "+testNo+", "+testName+", "+preBy+", "+fyBy+", "+vFirstBy+", "+vSecondBy+", "+pendingPadb);
        patientService.saveOrUpdateInfo(employeeId,accessionNo,voucherNo,testNo,testName,preBy,fyBy,vFirstBy,vSecondBy,pendingPadb);
    }
    @GetMapping("/completeSaveOrUpdateInfo")
    public void completeSaveOrUpdateInfo(@PathVariable("employeeId")String employeeId,
                             @RequestParam(value = "accessionNo")String accessionNo,
                             @RequestParam(value = "voucherNo")String voucherNo,
                             @RequestParam(value = "testNo")String testNo,
                             @RequestParam(value = "testName")String testName,
                             @RequestParam(value = "preBy")String preBy,
                             @RequestParam(value = "fyBy")String fyBy,
                             @RequestParam(value = "vFirstBy")String vFirstBy,
                             @RequestParam(value = "vSecondBy")String vSecondBy,
                             @RequestParam(value = "pendingPadb")String pendingPadb)
    {
        patientService.completeSaveOrUpdateInfo(employeeId,accessionNo,voucherNo,testNo,testName,preBy,fyBy,vFirstBy,vSecondBy,pendingPadb);
    }
}
