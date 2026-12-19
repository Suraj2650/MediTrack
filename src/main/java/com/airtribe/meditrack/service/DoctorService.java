package com.airtribe.meditrack.service;
import com.airtribe.meditrack.entity.Doctor; import com.airtribe.meditrack.interfaces.Searchable; import com.airtribe.meditrack.util.DataStore; import java.util.*;
public class DoctorService implements Searchable<Doctor> {
    private final DataStore<Doctor> store; public DoctorService(DataStore<Doctor> store){this.store=store;}
    public void addDoctor(Doctor d){store.add(d.getId(),d);} public List<Doctor> getAllDoctors(){return store.findAll();}
    public Doctor findById(int id){return store.findById(id).orElseThrow(()->new IllegalArgumentException("Doctor not found: "+id));}
    @Override public List<Doctor> search(String q){return store.findAll().stream().filter(d->matches(d.getName(),q)||matches(d.getSpecialization(),q)||String.valueOf(d.getId()).equals(q)).toList();}
}
