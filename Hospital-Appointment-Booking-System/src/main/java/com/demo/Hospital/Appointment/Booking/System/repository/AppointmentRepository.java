package com.demo.Hospital.Appointment.Booking.System.repository;

import com.demo.Hospital.Appointment.Booking.System.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
