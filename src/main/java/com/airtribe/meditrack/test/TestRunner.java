package com.airtribe.meditrack.test;
import com.airtribe.meditrack.entity.*; import com.airtribe.meditrack.service.*; import com.airtribe.meditrack.util.*; import java.time.LocalDateTime;
/** Manual test runner; no JUnit dependency required. */
public class TestRunner {
    private static int passed=0,failed=0;
    public static void main(String[] args){run("Person/Doctor inheritance",()->{Doctor d=new Doctor(1,"Asha",40,"Female","9876543210","Cardiology",500);check(d instanceof Person);check(d.getName().equals("Asha"));});run("Patient deep clone",()->{Patient p=new Patient(2,"Ravi",30,"Male","9876543211","O+");p.addMedicalNote("Allergy");Patient c=p.clone();c.addMedicalNote("Follow-up");check(p.getMedicalNotes().size()==1&&c.getMedicalNotes().size()==2);});run("Immutable bill summary",()->{BillSummary s=new Bill(3,1000,.18).toSummary();check(s.getTotal()==1180.0);});run("Appointment conflict prevention",()->{DataStore<Doctor>d=new DataStore<>();DataStore<Patient>p=new DataStore<>();DataStore<Appointment>a=new DataStore<>();d.add(4,new Doctor(4,"Doc",40,"M","9876543210","General",500));p.add(5,new Patient(5,"Pat",20,"F","9876543211","A+"));AppointmentService service=new AppointmentService(a,d,p);LocalDateTime t=LocalDateTime.now().plusDays(2);service.book(4,5,t);expect(IllegalStateException.class,()->service.book(4,5,t));});System.out.println("\nTests passed: "+passed+", failed: "+failed);if(failed>0)throw new AssertionError("Some tests failed");}
    private static void run(String name,Runnable r){try{r.run();passed++;System.out.println("[PASS] "+name);}catch(Throwable t){failed++;System.out.println("[FAIL] "+name+" -> "+t);}}
    private static void check(boolean condition){if(!condition)throw new AssertionError("Condition was false");}
    private static void expect(Class<? extends Throwable> type,Runnable r){try{r.run();throw new AssertionError("Expected "+type.getSimpleName());}catch(Throwable t){if(!type.isInstance(t))throw t;}}
}
