package com.ati.kepz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Immutable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientAccessionInfo {
    @Id
    private String accessionNo;
    private String storagePath;
    private String tblAccessionNo;
    private String Strlocation;
    private String network;
}
