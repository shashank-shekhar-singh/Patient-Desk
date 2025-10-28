package com.patientdesk.dto;

import com.patientdesk.dto.validators.OnCreate;
import com.patientdesk.dto.validators.OnUpdate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Address is required")
    private String address;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "Date of Birth is required")
    private String dateOfBirth;

    @NotBlank(groups = OnCreate.class, message = "Registered Date is required")
    private String registeredDate;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
