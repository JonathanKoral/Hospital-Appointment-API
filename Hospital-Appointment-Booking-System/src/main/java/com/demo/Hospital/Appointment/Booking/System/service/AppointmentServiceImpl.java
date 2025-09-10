package com.demo.Hospital.Appointment.Booking.System.service;

import com.demo.Hospital.Appointment.Booking.System.exceptions.APIException;
import com.demo.Hospital.Appointment.Booking.System.exceptions.DoctorNotFoundException;
import com.demo.Hospital.Appointment.Booking.System.exceptions.ResourceNotFoundException;
import com.demo.Hospital.Appointment.Booking.System.model.Appointment;
import com.demo.Hospital.Appointment.Booking.System.model.Doctor;
import com.demo.Hospital.Appointment.Booking.System.payload.AppointmentDTO;
import com.demo.Hospital.Appointment.Booking.System.repository.AppointmentRepository;
import com.demo.Hospital.Appointment.Booking.System.repository.DoctorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService{

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public AppointmentDTO createAppointment(AppointmentDTO appointmentDTO) {
        if(appointmentDTO.getDoctor() == null || appointmentDTO.getDoctor().trim() == "") {
            throw new APIException("Doctor cannot be null");
        }
        Doctor doctor = doctorRepository.findByDoctorName(appointmentDTO.getDoctor());
        if(doctor == null) {
            throw new DoctorNotFoundException("Doctor named " + appointmentDTO.getDoctor() + " dosent exist");
        }

        Appointment appointment = modelMapper.map(appointmentDTO, Appointment.class);
        Appointment savedAppointment = appointmentRepository.save(appointment);

        return modelMapper.map(savedAppointment, AppointmentDTO.class);
    }

    @Override
    public List<AppointmentDTO> getAllAppointments() {
        List<Appointment> appointments = appointmentRepository.findAll();
        if(appointments.isEmpty()) {
            throw new APIException("No appointments created");
        }

        List<AppointmentDTO> appointmentDTOS = appointments.stream()
                .map(appointment -> modelMapper.map(appointment, AppointmentDTO.class))
                .toList();

        return appointmentDTOS;
    }

    @Override
    public AppointmentDTO deleteAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", "AppointmentId", id));
        appointmentRepository.delete(appointment);
        return modelMapper.map(appointment, AppointmentDTO.class);
    }

}
