package com.epam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext container= new FileSystemXmlApplicationContext("C:\\Users\\chandrashekharM\\Desktop\\SPRING\\ConstructorInjection\\src\\beans.xml");

        Object obj=container.getBean("doctor1");
        Doctor d=(Doctor) obj;

        Doctor d2=(Doctor) container.getBean("doctor2");
        Doctor d3=(Doctor) container.getBean("doctor3");

        Patient p1=(Patient) container.getBean("patient1");


        System.out.println(p1.getMedicines());
        System.out.println(p1.getSymptoms());
        System.out.println(p1.getTestResults());
        System.out.println(p1.getDoctor());

        System.out.println(p1.getDoctor().getDoctorId());
        System.out.println(p1.getDoctor().getDoctorName());


    }
}
