package com.demo.Hospital.Appointment.Booking.System.controller;


import com.demo.Hospital.Appointment.Booking.System.model.Doctor;
import com.demo.Hospital.Appointment.Booking.System.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/newDoctor")
    public ResponseEntity<Doctor> createDoctor(@Valid @RequestBody Doctor doctor) {
        Doctor newDoctor = doctorService.createDoctor(doctor);
        return new ResponseEntity<>(newDoctor, HttpStatus.CREATED);
    }

    @GetMapping("/allDoctorslist")
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> allDoctors = doctorService.getAllDoctors();
        return new ResponseEntity<>(allDoctors, HttpStatus.OK);
    }

    //@GetMapping("/availableDatesByDoctor/{doctor}")


//    @PostMapping("/createSchedule")
//    public ResponseEntity<AvailableDate> addDate(@RequestBody AvailableDate availableDate) {
//        AvailableDate createdDate = doctorService.addDate(availableDate);
//        return new ResponseEntity<>(createdDate, HttpStatus.OK);
//    }
}
