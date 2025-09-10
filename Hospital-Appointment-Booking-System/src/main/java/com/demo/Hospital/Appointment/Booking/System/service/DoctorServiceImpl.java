package com.demo.Hospital.Appointment.Booking.System.service;

import com.demo.Hospital.Appointment.Booking.System.exceptions.APIException;
import com.demo.Hospital.Appointment.Booking.System.exceptions.DoctorNotFoundException;
import com.demo.Hospital.Appointment.Booking.System.model.Doctor;
import com.demo.Hospital.Appointment.Booking.System.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public Doctor createDoctor(Doctor doctor) {
        if(doctor.getDoctorName() == null || doctor.getDoctorName().trim() == "") {
            throw new APIException("Doctor name cannot be null");
        }
        Doctor foundDoctor = doctorRepository.findByDoctorName(doctor.getDoctorName());
        if(foundDoctor != null) {
            throw new APIException("Doctor named " + foundDoctor.getDoctorName() + " already exists");
        }

        Doctor newDoctor = doctorRepository.save(doctor);
        return newDoctor;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = doctorRepository.findAll();
        if(doctors.isEmpty()) {
            throw new DoctorNotFoundException("No Doctors Found");
        }
        return doctors;
    }

//    @Override
//    public AvailableDate addDate(AvailableDate availableDate) {
//        return null;
//    }
}
