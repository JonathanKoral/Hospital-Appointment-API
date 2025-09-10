package com.demo.Hospital.Appointment.Booking.System.payload;

public class AppointmentDTO {
    private Long idApp;
    private String doctor;
    private String patient;
    private String date;

    public AppointmentDTO(Long idApp, String doctor, String patient, String date) {
        this.idApp = idApp;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    public AppointmentDTO() {}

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
