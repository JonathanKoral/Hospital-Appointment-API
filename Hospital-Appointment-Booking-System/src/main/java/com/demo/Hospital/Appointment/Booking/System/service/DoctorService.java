package com.demo.Hospital.Appointment.Booking.System.service;


import com.demo.Hospital.Appointment.Booking.System.model.Doctor;

import java.util.List;

public interface DoctorService {
    Doctor createDoctor(Doctor doctor);

    List<Doctor> getAllDoctors();

    //AvailableDate addDate(AvailableDate availableDate);
}
