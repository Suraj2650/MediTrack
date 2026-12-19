package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.*;
import java.util.*;

/** Console entry point for MediTrack. */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final DataStore<Doctor> DOCTORS = new DataStore<>();
    private static final DataStore<Patient> PATIENTS = new DataStore<>();
    private static final DataStore<Appointment> APPOINTMENTS = new DataStore<>();
    private static final DoctorService doctorService = new DoctorService(DOCTORS);
    private static final PatientService patientService = new PatientService(PATIENTS);
    private static final AppointmentService appointmentService = new AppointmentService(APPOINTMENTS, DOCTORS, PATIENTS);

    public static void main(String[] args) {
        System.out.println("\n==================================================\n              M E D I T R A C K\n        Clinic & Appointment Management\n==================================================");
        if (Arrays.asList(args).contains("--loadData")) {
            CSVUtil.loadDoctors(DOCTORS, Constants.DATA_DIR.resolve("doctors.csv"));
            CSVUtil.loadPatients(PATIENTS, Constants.DATA_DIR.resolve("patients.csv"));
            CSVUtil.loadAppointments(APPOINTMENTS, DOCTORS, PATIENTS, Constants.DATA_DIR.resolve("appointments.csv"));
            int maxId = java.util.stream.Stream.of(DOCTORS.findAll().stream().mapToInt(Doctor::getId).max().orElse(0), PATIENTS.findAll().stream().mapToInt(Patient::getId).max().orElse(0), APPOINTMENTS.findAll().stream().mapToInt(Appointment::getId).max().orElse(0)).mapToInt(Integer::intValue).max().orElse(0);
            IdGenerator.ensureAtLeast(maxId + 1);
            System.out.println("Saved data loaded.");
        }
        seedDemoDataIfEmpty();
        runMenu();
    }

    private static void seedDemoDataIfEmpty() {
        if (DOCTORS.findAll().isEmpty()) {
            doctorService.addDoctor(new Doctor(IdGenerator.nextId(), "Asha Mehta", 42, "Female", "9876543210", "Cardiology", 900));
            doctorService.addDoctor(new Doctor(IdGenerator.nextId(), "Rohan Shah", 36, "Male", "9876543211", "Dermatology", 700));
        }
        if (PATIENTS.findAll().isEmpty()) {
            patientService.addPatient(new Patient(IdGenerator.nextId(), "Neha Patil", 27, "Female", "9876543212", "O+"));
        }
    }

    private static void runMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n---------------- MAIN MENU ----------------");
            System.out.println("1. Register doctor       2. Register patient");
            System.out.println("3. List doctors          4. List patients");
            System.out.println("5. Book appointment      6. List appointments");
            System.out.println("7. Cancel appointment    8. Generate bill");
            System.out.println("9. Search people         10. Save data");
            System.out.println("0. Exit");
            int choice = readInt("Choose: ");
            try {
                switch (choice) {
                    case 1 -> addDoctor();
                    case 2 -> addPatient();
                    case 3 -> doctorService.getAllDoctors().forEach(System.out::println);
                    case 4 -> patientService.getAllPatients().forEach(System.out::println);
                    case 5 -> bookAppointment();
                    case 6 -> appointmentService.getAllAppointments().forEach(System.out::println);
                    case 7 -> cancelAppointment();
                    case 8 -> generateBill();
                    case 9 -> searchPeople();
                    case 10 -> saveData();
                    case 0 -> { saveData(); running = false; System.out.println("MediTrack closed. Goodbye."); }
                    default -> System.out.println("Invalid choice. Select 0-10.");
                }
            } catch (RuntimeException ex) {
                System.out.println("Operation failed: " + ex.getMessage());
            }
        }
    }

    private static void addDoctor() {
        String name = readText("Name: "); int age = readInt("Age: "); String gender = readText("Gender: ");
        String phone = readText("Phone: "); String specialization = readText("Specialization: ");
        double fee = readDouble("Consultation fee: ");
        Doctor doctor = new Doctor(IdGenerator.nextId(), name, age, gender, phone, specialization, fee);
        doctorService.addDoctor(doctor); System.out.println("Doctor registered: " + doctor);
    }
    private static void addPatient() {
        String name = readText("Name: "); int age = readInt("Age: "); String gender = readText("Gender: ");
        String phone = readText("Phone: "); String blood = readText("Blood group: ");
        Patient patient = new Patient(IdGenerator.nextId(), name, age, gender, phone, blood);
        patientService.addPatient(patient); System.out.println("Patient registered: " + patient);
    }
    private static void bookAppointment() {
        listDoctors(); listPatients();
        int doctorId = readInt("Doctor ID: "); int patientId = readInt("Patient ID: ");
        var date = DateUtil.parseDateTime(readText("Appointment date/time (yyyy-MM-dd HH:mm): "));
        Appointment appointment = appointmentService.book(doctorId, patientId, date);
        System.out.println("Booked: " + appointment);
    }
    private static void listDoctors() { doctorService.getAllDoctors().forEach(System.out::println); }
    private static void listPatients() { patientService.getAllPatients().forEach(System.out::println); }
    private static void cancelAppointment() {
        appointmentService.getAllAppointments().forEach(System.out::println);
        appointmentService.cancel(readInt("Appointment ID: ")); System.out.println("Appointment cancelled.");
    }
    private static void generateBill() {
        int appointmentId = readInt("Appointment ID: ");
        Appointment appointment = appointmentService.findById(appointmentId);
        Bill bill = new BillingService().generateBill(appointment.getDoctor().getConsultationFee(), "STANDARD");
        System.out.println("Bill generated: " + bill);
        System.out.println("Immutable summary: " + bill.toSummary());
    }
    private static void searchPeople() {
        String query = readText("Search name or ID: ").trim();
        doctorService.search(query).forEach(System.out::println);
        patientService.search(query).forEach(System.out::println);
    }
    private static void saveData() {
        CSVUtil.saveDoctors(DOCTORS, Constants.DATA_DIR.resolve("doctors.csv"));
        CSVUtil.savePatients(PATIENTS, Constants.DATA_DIR.resolve("patients.csv"));
        CSVUtil.saveAppointments(APPOINTMENTS, Constants.DATA_DIR.resolve("appointments.csv"));
        System.out.println("Data saved to " + Constants.DATA_DIR.toAbsolutePath());
    }
    private static String readText(String prompt) { System.out.print(prompt); return INPUT.nextLine().trim(); }
    private static int readInt(String prompt) { while (true) { try { return Integer.parseInt(readText(prompt)); } catch (NumberFormatException e) { System.out.println("Enter a valid whole number."); } } }
    private static double readDouble(String prompt) { while (true) { try { return Double.parseDouble(readText(prompt)); } catch (NumberFormatException e) { System.out.println("Enter a valid amount."); } } }
}
