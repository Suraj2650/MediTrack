package com.airtribe.meditrack.entity;
import java.time.LocalDateTime; import java.util.Objects;
public class Appointment implements Cloneable {
    private final int id; private final Doctor doctor; private final Patient patient; private final LocalDateTime dateTime; private AppointmentStatus status;
    public Appointment(int id,Doctor doctor,Patient patient,LocalDateTime dateTime){if(id<=0)throw new IllegalArgumentException("Invalid appointment ID");this.id=id;this.doctor=Objects.requireNonNull(doctor);this.patient=Objects.requireNonNull(patient);this.dateTime=Objects.requireNonNull(dateTime);this.status=AppointmentStatus.CONFIRMED;}
    public int getId(){return id;} public Doctor getDoctor(){return doctor;} public Patient getPatient(){return patient;} public LocalDateTime getDateTime(){return dateTime;} public AppointmentStatus getStatus(){return status;}
    public void cancel(){if(status==AppointmentStatus.CANCELLED)throw new IllegalStateException("Appointment already cancelled");status=AppointmentStatus.CANCELLED;}
    @Override public Appointment clone(){return new Appointment(id,doctor.clone(),patient.clone(),dateTime);}
    @Override public String toString(){return "Appointment{ID="+id+", Doctor="+doctor.getName()+", Patient="+patient.getName()+", At="+dateTime+", Status="+status+"}";}
}
