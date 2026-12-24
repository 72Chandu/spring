package com.epam;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Patient {

    private String patientName;
    private List<String> medicines;
    private Set<String> symptoms;
    private Map<String, Integer> testResults;
    private Doctor doctor;

    public Patient(){

    }

    public Patient(String patientName, List<String> medicines, Set<String>symptoms,Map<String,Integer>testResults,Doctor doctor) {
        this.patientName = patientName;
        this.doctor=doctor;
        this.medicines=medicines;
        this.symptoms=symptoms;
        this.testResults=testResults;
    }
    public String getPatientName() {
        return patientName;
    }

    public List<String> getMedicines() {
        return medicines;
    }

    public Set<String> getSymptoms() {
        return symptoms;
    }

    public Map<String, Integer> getTestResults() {
        return testResults;
    }

    public Doctor getDoctor() {
        return doctor;
    }
}