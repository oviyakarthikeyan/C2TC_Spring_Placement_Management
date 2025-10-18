package com.tnsif.placement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "college")
public class College {

    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long collegeId;

    // Variables (columns)
    private String collegeName;
    private String collegeAddress;
    private String collegeCity;
    private String collegeState;
    private String collegeEmail;
    private String collegePhone;

    // Constructors
    public College() {
    }

    public College(Long collegeId, String collegeName, String collegeAddress,
                   String collegeCity, String collegeState,
                   String collegeEmail, String collegePhone) {
        this.collegeId = collegeId;
        this.collegeName = collegeName;
        this.collegeAddress = collegeAddress;
        this.collegeCity = collegeCity;
        this.collegeState = collegeState;
        this.collegeEmail = collegeEmail;
        this.collegePhone = collegePhone;
    }

    // Getters and Setters
    public Long getCollegeId() {
        return collegeId;
    }

    public void setCollegeId(Long collegeId) {
        this.collegeId = collegeId;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getCollegeAddress() {
        return collegeAddress;
    }

    public void setCollegeAddress(String collegeAddress) {
        this.collegeAddress = collegeAddress;
    }

    public String getCollegeCity() {
        return collegeCity;
    }

    public void setCollegeCity(String collegeCity) {
        this.collegeCity = collegeCity;
    }

    public String getCollegeState() {
        return collegeState;
    }

    public void setCollegeState(String collegeState) {
        this.collegeState = collegeState;
    }

    public String getCollegeEmail() {
        return collegeEmail;
    }

    public void setCollegeEmail(String collegeEmail) {
        this.collegeEmail = collegeEmail;
    }

    public String getCollegePhone() {
        return collegePhone;
    }

    public void setCollegePhone(String collegePhone) {
        this.collegePhone = collegePhone;
    }

    // toString()
    @Override
    public String toString() {
        return "College{" +
                "collegeId=" + collegeId +
                ", collegeName='" + collegeName + '\'' +
                ", collegeAddress='" + collegeAddress + '\'' +
                ", collegeCity='" + collegeCity + '\'' +
                ", collegeState='" + collegeState + '\'' +
                ", collegeEmail='" + collegeEmail + '\'' +
                ", collegePhone='" + collegePhone + '\'' +
                '}';
    }
}
