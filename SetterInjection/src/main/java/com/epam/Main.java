package com.epam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //create a spring container
        ApplicationContext container= new FileSystemXmlApplicationContext("C:\\Users\\chandrashekharM\\Desktop\\SPRING\\SetterInjection\\src\\beans.xml");

        System.out.println("************Empty bean object of address *********************");

        Object obj = container.getBean("Address1");
        Address ad1=(Address) obj;
        System.out.println(ad1.getCity());
        System.out.println(ad1.getCountry());
        System.out.println(ad1.getState());

        System.out.println("***************creating the bean Address******************");

        Address ad2=(Address)container.getBean("Address2");
        System.out.println(ad2.getCity());
        System.out.println(ad2.getCountry());
        System.out.println(ad2.getState());

        System.out.println("************Empty bean object of student *********************");

        Student s1=(Student) container.getBean("student1");
        System.out.println(s1.getId());
        System.out.println(s1.getName());
        System.out.println(s1.getAddress());

        System.out.println("***************creating the bean Student ******************");

        Student s3=(Student) container.getBean("student3");
        System.out.println(s3.getId());
        System.out.println(s3.getName());
        System.out.println(s3.getAddress());
        System.out.println(s3.getAddress().getCity());
        System.out.println(s3.getAddress().getState());
        System.out.println(s3.getAddress().getCountry());
        System.out.println(s3.getAddress().getClass());

        System.out.println("***************Work on Non primitive data ******************");
        NonPrimitive np=(NonPrimitive) container.getBean("nonprimitive");
        System.out.println(np.getSubjects());
        System.out.println(np.getMarks());
        System.out.println(np.getSkills());





    }
}
