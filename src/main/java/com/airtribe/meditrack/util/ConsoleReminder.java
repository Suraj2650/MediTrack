package com.airtribe.meditrack.util;
import com.airtribe.meditrack.entity.Appointment;
public class ConsoleReminder implements AppointmentObserver { public void onAppointmentCreated(Appointment a){System.out.println("[Reminder] Appointment confirmed for "+a.getPatient().getName()+" with Dr. "+a.getDoctor().getName()+" at "+a.getDateTime());} }
