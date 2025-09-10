package com.demo.Hospital.Appointment.Booking.System.repository;

import com.demo.Hospital.Appointment.Booking.System.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Doctor findByDoctorName(String doctorName);
}
