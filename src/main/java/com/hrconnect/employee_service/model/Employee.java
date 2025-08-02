package com.hrconnect.employee_service.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="employee")
public class Employee{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(name = "first_name",nullable=false)
private String firstName;
@Column(name="last_name",nullable = false)
private String lastName;
@Column(unique = true,nullable = false)
private String email;
@Column(name = "phone_number")
private String phoneNumber;
private String department;
private String designation;
@Column(name = "date_of_joining")
private LocalDate dateOfJoining;
@Column(name = "is_active")
private Boolean isActive=true;
@CreationTimestamp
@Column(name = "created_at",updatable=false)
private LocalDateTime createdAt;
@UpdateTimestamp
@Column(name = "updated_at")
private LocalDateTime updatedAt;
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getFirstName() {
    return firstName;
}
public void setFirstName(String firstName) {
    this.firstName = firstName;
}
public String getLastName() {
    return lastName;
}
public void setLastName(String lastName) {
    this.lastName = lastName;
}
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email = email;
}
public String getPhoneNumber() {
    return phoneNumber;
}
public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
}
public String getDepartment() {
    return department;
}
public void setDepartment(String department) {
    this.department = department;
}
public String getDesignation() {
    return designation;
}
public void setDesignation(String designation) {
    this.designation = designation;
}
public LocalDate getDateOfJoining() {
    return dateOfJoining;
}
public void setDateOfJoining(LocalDate dateOfJoining) {
    this.dateOfJoining = dateOfJoining;
}
public Boolean getIsActive() {
    return isActive;
}
public void setIsActive(Boolean isActive) {
    this.isActive = isActive;
}
public LocalDateTime getCreatedAt() {
    return createdAt;
}
public LocalDateTime getUpdatedAt() {
    return updatedAt;
}
}

