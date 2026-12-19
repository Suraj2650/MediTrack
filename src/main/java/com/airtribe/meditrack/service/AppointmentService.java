package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.*; import com.airtribe.meditrack.exception.AppointmentNotFoundException; import com.airtribe.meditrack.util.*; import java.time.LocalDateTime; import java.util.*;
public class AppointmentService {
    private final DataStore<Appointment> appointments; private final DataStore<Doctor> doctors; private final DataStore<Patient> patients; private final List<AppointmentObserver> observers=new ArrayList<>();
    public AppointmentService(DataStore<Appointment>a,DataStore<Doctor>d,DataStore<Patient>p){appointments=a;doctors=d;patients=p;observers.add(new ConsoleReminder());}
    public Appointment book(int doctorId,int patientId,LocalDateTime time){Doctor doctor=doctors.findById(doctorId).orElseThrow(()->new IllegalArgumentException("Doctor not found"));Patient patient=patients.findById(patientId).orElseThrow(()->new IllegalArgumentException("Patient not found"));if(time.isBefore(LocalDateTime.now()))throw new IllegalArgumentException("Appointment must be in the future");boolean conflict=appointments.findAll().stream().anyMatch(a->a.getDoctor().getId()==doctorId&&a.getStatus()!=AppointmentStatus.CANCELLED&&a.getDateTime().equals(time));if(conflict)throw new IllegalStateException("Doctor already has an appointment at this time");Appointment a=new Appointment(IdGenerator.nextId(),doctor,patient,time);appointments.add(a.getId(),a);observers.forEach(o->o.onAppointmentCreated(a));return a;}
    public List<Appointment> getAllAppointments(){return appointments.findAll();}
    public Appointment findById(int id){return appointments.findById(id).orElseThrow(()->new AppointmentNotFoundException("Appointment not found: "+id));}
    public void cancel(int id){findById(id).cancel();}
}
