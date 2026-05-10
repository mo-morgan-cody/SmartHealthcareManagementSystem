
package com.mycompany.smarthealthcaremanagementsystem;
import java.util.ArrayList;
public class Doctor extends Person{
    private String specialization;
    private ArrayList<Patient> patients;

    public Doctor(String specialization,String name, int age) {
        super(name, age);
        this.specialization = specialization;
        this.patients=new ArrayList<>();
    }
    public void addPatient(Patient p){
        patients.add(p);
    }
    public void diagnosePatient(Patient p){
        String diagnos;
        if(p.getAge() > 50){
            diagnos = "hard disease";
        }
        else{
            diagnos = "normal disease";
        }
        p.setDiagnoses(diagnos);
        System.out.println("diagnoses is: " + p.getDiagnoses() + "for the patient: " + p.getName());
    }
    public void prescribeMedicine(Patient p){
        String d = p.getDiagnoses();
        String medicine;
        if(d.equals("hard disease")){
            System.out.println("long term medicin with high dose");
        }
        else{
            if(p.getAge() > 12 ){
                 System.out.println("short term medicin with mediam dose");//for adult person
            }
            else{
                 System.out.println("short term medicin with low dose");//for child person
            }
        }
    }
    public String getSpecialization() {
        return specialization;
    }

    public ArrayList<Patient> getPatients() {
        return patients;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Doctor name: " + getName());
        System.out.println("Doctor Specialization: " + getSpecialization());
        
        for(Patient p : patients){
            System.out.println(p.getName());
        }
    }
    
    
}