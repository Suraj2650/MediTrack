package com.airtribe.meditrack.entity;
public class Doctor extends Person implements Cloneable {
    private String specialization; private double consultationFee;
    public Doctor(int id,String name,int age,String gender,String phoneNumber,String specialization,double consultationFee){
        super(id,name,age,gender,phoneNumber); setSpecialization(specialization); setConsultationFee(consultationFee);
    }
    public String getSpecialization(){return specialization;} public double getConsultationFee(){return consultationFee;}
    public void setSpecialization(String specialization){if(specialization==null||specialization.isBlank())throw new IllegalArgumentException("Specialization is required");this.specialization=specialization.trim();}
    public void setConsultationFee(double fee){if(fee<0)throw new IllegalArgumentException("Fee cannot be negative");this.consultationFee=fee;}
    @Override public Doctor clone(){return new Doctor(getId(),getName(),getAge(),getGender(),getPhoneNumber(),specialization,consultationFee);}
    @Override public String toString(){return "Doctor{"+super.toString()+", Specialization="+specialization+", Fee="+consultationFee+"}";}
}
