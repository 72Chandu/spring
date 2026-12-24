package com.epam;


public class Doctor {
    private Integer doctorId;
    private String doctorName;


    public Doctor(Integer doctorId) {
        System.out.println("Single parameterize constructor invoke");
        this.doctorId = doctorId;
    }

    public Doctor(String doctorName, Integer doctorId){
        System.out.println("parameterize constructor invoke");
        this.doctorId=doctorId;
        this.doctorName=doctorName;
    }

    public Doctor() {
        System.out.println("Default constructor invoke ");
    }

    public String getDoctorName() {
        return doctorName;
    }

    public Integer getDoctorId() {
        return doctorId;
    }
}