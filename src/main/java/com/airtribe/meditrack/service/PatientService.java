package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.Patient; import com.airtribe.meditrack.interfaces.Searchable; import com.airtribe.meditrack.util.DataStore; import java.util.*;
public class PatientService implements Searchable<Patient> {
    private final DataStore<Patient> store; public PatientService(DataStore<Patient> store){this.store=store;}
    public void addPatient(Patient p){store.add(p.getId(),p);} public List<Patient> getAllPatients(){return store.findAll();}
    public Patient findById(int id){return store.findById(id).orElseThrow(()->new IllegalArgumentException("Patient not found: "+id));}
    @Override public List<Patient> search(String q){return store.findAll().stream().filter(p->matches(p.getName(),q)||String.valueOf(p.getId()).equals(q)).toList();}
}
