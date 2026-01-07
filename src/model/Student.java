/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Khoa Bug
 */
public class Student {
    //MSSV, Name, Age, Major, Gender
    String mssv, name;
    int age;
    String major, gender;
    
    // QE200001 Nguyên Thị Khoa
    // QE200002 Nguyên Thị Khoa

    public Student(String mssv, String name, int age, String major, String gender) {
        this.mssv = mssv;
        this.name = name;
        this.age = age;
        this.major = major;
        this.gender = gender;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return mssv + "|" + name + "|" + age + "|" + major + "|" + gender;
    }
    
}
