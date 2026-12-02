package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.PatientRequestsDTO;
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient){
        PatientResponseDTO patientDTO = new PatientResponseDTO();
        patientDTO.setId(patient.getId().toString());
        patientDTO.setName(patient.getName());
        patientDTO.setAddress(patient.getAddress());
        patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        patientDTO.setEmail(patient.getEmail());


        return patientDTO;
    }

    public static Patient toModel(PatientRequestsDTO patientRequestsDTO){
        Patient patient = new Patient();
        patient.setName(patientRequestsDTO.getName());
        patient.setAddress(patientRequestsDTO.getAddress());
        patient.setEmail(patientRequestsDTO.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestsDTO.getDateOfBirth()));
        patient.setRegisteredData(LocalDate.parse(patientRequestsDTO.getRegisteredDate()));
        return patient;
    }
}
