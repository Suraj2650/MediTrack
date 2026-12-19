package com.airtribe.meditrack.entity;
import java.util.ArrayList; import java.util.List;
public class Patient extends Person implements Cloneable {
    private String bloodGroup; private final List<String> medicalNotes = new ArrayList<>();
    public Patient(int id,String name,int age,String gender,String phoneNumber,String bloodGroup){super(id,name,age,gender,phoneNumber);setBloodGroup(bloodGroup);}
    public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String bloodGroup){if(bloodGroup==null||!bloodGroup.matches("(?i)(A|B|AB|O)[+-]"))throw new IllegalArgumentException("Invalid blood group");this.bloodGroup=bloodGroup.toUpperCase();}
    public List<String> getMedicalNotes(){return List.copyOf(medicalNotes);} public void addMedicalNote(String note){if(note==null||note.isBlank())throw new IllegalArgumentException("Note cannot be empty");medicalNotes.add(note.trim());}
    @Override public Patient clone(){Patient copy=new Patient(getId(),getName(),getAge(),getGender(),getPhoneNumber(),bloodGroup);medicalNotes.forEach(copy::addMedicalNote);return copy;}
    @Override public String toString(){return "Patient{"+super.toString()+", Blood group="+bloodGroup+", Notes="+medicalNotes.size()+"}";}
}
