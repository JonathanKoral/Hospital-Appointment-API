package com.demo.Hospital.Appointment.Booking.System.service;

import com.demo.Hospital.Appointment.Booking.System.model.Appointment;
import com.demo.Hospital.Appointment.Booking.System.payload.AppointmentDTO;

import java.util.List;

public interface AppointmentService {

    AppointmentDTO createAppointment(AppointmentDTO appointmentDTO);

    List<AppointmentDTO> getAllAppointments();

    AppointmentDTO deleteAppointment(Long id);
}
