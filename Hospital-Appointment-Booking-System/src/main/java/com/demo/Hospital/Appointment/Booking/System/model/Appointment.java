package com.demo.Hospital.Appointment.Booking.System.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;


@Entity
@Table(name = "appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idApp;

    @NotBlank
    private String doctor;

    private String patient;

    private String date;

    public Appointment(Long idApp, String doctor, String patient, String date) {
        this.idApp = idApp;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    public Appointment() {}

    public Long getIdApp() {
        return idApp;
    }

    public void setIdApp(Long idApp) {
        this.idApp = idApp;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getPatient() {
        return patient;
    }

    public void setPatient(String patient) {
        this.patient = patient;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
