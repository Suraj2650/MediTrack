package com.airtribe.meditrack.entity;
import com.airtribe.meditrack.util.Validator;
import java.util.Objects;
public class Person extends MedicalEntity {

    private int id;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;


    public Person(int id, String name, int age, String gender, String phoneNumber) {
        setId(id);
        setName(name);
        setAge(age);
        setGender(gender);
        setPhoneNumber(phoneNumber);
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getGender(){
        return gender;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setId(int id){ if(id<=0) throw new IllegalArgumentException("ID must be positive"); this.id=id; }
    public void setName(String name){ Validator.requireText(name,"Name"); this.name=name.trim(); }
    public void setAge(int age){ if(age<0 || age>120) throw new IllegalArgumentException("Age must be between 0 and 120"); this.age=age; }
    public void setGender(String gender){ Validator.requireText(gender,"Gender"); this.gender=gender.trim(); }
    public void setPhoneNumber(String phoneNumber){ if(phoneNumber==null || !phoneNumber.matches("[+0-9 -]{7,18}")) throw new IllegalArgumentException("Invalid phone number"); this.phoneNumber=phoneNumber.trim(); }
    @Override public String getDisplayLabel(){return getName()+" (ID: "+getId()+")";}
    @Override public boolean equals(Object o){ if(this==o)return true; if(!(o instanceof Person p))return false; return id==p.id; }
    @Override public int hashCode(){return Objects.hash(id);}
    @Override public String toString(){return "ID="+id+", Name="+name+", Age="+age+", Gender="+gender+", Phone="+phoneNumber;}
}
