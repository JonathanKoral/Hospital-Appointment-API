package com.demo.Hospital.Appointment.Booking.System.controller;

import com.demo.Hospital.Appointment.Booking.System.model.Appointment;
import com.demo.Hospital.Appointment.Booking.System.model.Doctor;
import com.demo.Hospital.Appointment.Booking.System.payload.AppointmentDTO;
import com.demo.Hospital.Appointment.Booking.System.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.List;

@RestController
public class AppointmentController {
    
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/setAppointment")
    public ResponseEntity<AppointmentDTO> createAppointment(@Valid @RequestBody AppointmentDTO appointmentDTO) {
        AppointmentDTO savedAppointmentDTO = appointmentService.createAppointment(appointmentDTO);
        return new ResponseEntity<>(savedAppointmentDTO, HttpStatus.CREATED);
    }

    @GetMapping("/appointments")
    public ResponseEntity<List<AppointmentDTO>> getAllAppointments() {
        List<AppointmentDTO> appointments = appointmentService.getAllAppointments();
        return new ResponseEntity<>(appointments, HttpStatus.OK);
    }

    @DeleteMapping("/deleteAppointment/{id}")
    public ResponseEntity<AppointmentDTO> deleteAppointment(@PathVariable Long id) {
        AppointmentDTO deletedAppointment = appointmentService.deleteAppointment(id);
        return new ResponseEntity<>(deletedAppointment, HttpStatus.OK);
    }

}
