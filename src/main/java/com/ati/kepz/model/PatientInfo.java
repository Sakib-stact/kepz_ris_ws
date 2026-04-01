package com.ati.kepz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Immutable;
import org.springframework.data.annotation.ReadOnlyProperty;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientInfo {
    @Id
    private String voucherNo;
    private String voucherDate;
    private String deliveryDate;
    private String accessionNo;
    private String regNo;
    private String testNo;
    private String testName;
    private String patientName;
    private String age;
    private String gender;
    private String refDoctor;
    private String finalizeBy;
    private String finalizeById;
    private String finalizeByName;
    private String preparedById;
    private String preparedByName;
    private String verifiedBy;
    private String verifiedByFirstId;
    private String verifiedByFirstName;
    private String verifiedBySecondId;
    private String verifiedBySecondName;
    private String empNo;
//    private String deptNo;
    private String yesCheck;
    private String noCheck;
    private String deptName;
    private String qualification;
    private String admissionNo;
    private String bed;
    private String storagePath;
}
