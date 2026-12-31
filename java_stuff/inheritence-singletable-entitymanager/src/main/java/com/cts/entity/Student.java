package com.cts.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_joined")
// @DiscriminatorValue(value = "student_type")
public class Student extends Person {
    private String schoolName;
    private float fee;
    private String sectionName;

    public Student(String schoolName, float fee, String sectionName) {
        this.schoolName = schoolName;
        this.fee = fee;
        this.sectionName = sectionName;
    }

    public Student() { }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public float getFee() {
        return fee;
    }

    public void setFee(float fee) {
        this.fee = fee;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    @Override
    public String toString() {
        return "Student [schoolName=" + schoolName + ", fee=" + fee + ", sectionName=" + sectionName + "]";
    }

}
